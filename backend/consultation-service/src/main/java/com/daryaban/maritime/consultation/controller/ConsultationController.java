package com.daryaban.maritime.consultation.controller;

import com.daryaban.maritime.consultation.dto.ConsultationReplyRequest;
import com.daryaban.maritime.consultation.dto.ConsultationRequest;
import com.daryaban.maritime.consultation.dto.ConsultationResponse;
import com.daryaban.maritime.consultation.model.LegalConsultation;
import com.daryaban.maritime.consultation.repository.LegalConsultationRepository;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(
            ".pdf", ".doc", ".docx", ".jpg", ".jpeg", ".png", ".txt"
    );
    private static final SecureRandom RANDOM = new SecureRandom();

    private final LegalConsultationRepository repository;
    private final RestClient restClient;
    private final Path attachmentsRoot;

    public ConsultationController(
            LegalConsultationRepository repository,
            RestClient.Builder loadBalancedRestClientBuilder,
            @Value("${app.storage.attachments-dir:./uploads/consultations}") String attachmentsDir
    ) {
        this.repository = repository;
        this.restClient = loadBalancedRestClientBuilder.build();
        this.attachmentsRoot = Paths.get(attachmentsDir).toAbsolutePath().normalize();
    }

    @PostConstruct
    void initStorage() throws IOException {
        Files.createDirectories(attachmentsRoot);
    }

    @GetMapping
    public List<ConsultationResponse> listConsultations(@RequestParam(required = false) String status) {
        String statusFilter = status == null ? "" : status.trim().toUpperCase(Locale.ROOT);
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .filter(c -> statusFilter.isEmpty() || statusFilter.equalsIgnoreCase(c.getStatus()))
                .map(ConsultationResponse::from)
                .toList();
    }

    @GetMapping("/track/{trackingCode}")
    public ConsultationResponse trackByCode(@PathVariable String trackingCode) {
        LegalConsultation entity = repository.findByTrackingCodeIgnoreCase(trackingCode.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "کد پیگیری مورد نظر یافت نشد"));
        return ConsultationResponse.from(entity);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConsultationResponse> submitJson(@Valid @RequestBody ConsultationRequest request) {
        LegalConsultation saved = saveConsultation(request, null);
        return ResponseEntity.status(HttpStatus.CREATED).body(ConsultationResponse.from(saved));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ConsultationResponse> submitMultipart(
            @RequestParam("fullName") String fullName,
            @RequestParam(value = "companyName", required = false) String companyName,
            @RequestParam("phoneNumber") String phoneNumber,
            @RequestParam("email") String email,
            @RequestParam("practiceArea") String practiceArea,
            @RequestParam(value = "urgency", required = false, defaultValue = "NORMAL") String urgency,
            @RequestParam(value = "preferredLawyerId", required = false) Long preferredLawyerId,
            @RequestParam(value = "preferredLawyerName", required = false) String preferredLawyerName,
            @RequestParam("question") String question,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        validateTextFields(fullName, phoneNumber, email, practiceArea, question);
        ConsultationRequest request = new ConsultationRequest(
                fullName, companyName, phoneNumber, email, practiceArea,
                urgency, preferredLawyerId, preferredLawyerName, question
        );
        LegalConsultation saved = saveConsultation(request, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(ConsultationResponse.from(saved));
    }

    @PatchMapping("/{id}/reply")
    public ConsultationResponse replyToConsultation(
            @PathVariable Long id,
            @Valid @RequestBody ConsultationReplyRequest request
    ) {
        LegalConsultation consultation = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "درخواست مشاوره یافت نشد"));
        consultation.setStatus(request.status().trim().toUpperCase(Locale.ROOT));
        consultation.setExpertReply(request.expertReply().trim());
        consultation.setAssignedExpertName(
                request.assignedExpertName() == null || request.assignedExpertName().isBlank()
                        ? "کارشناس ارشد دپارتمان حقوق دریایی دریابان"
                        : request.assignedExpertName().trim()
        );
        return ConsultationResponse.from(repository.save(consultation));
    }

    @GetMapping("/{id}/attachment")
    public ResponseEntity<Resource> downloadAttachment(@PathVariable Long id) {
        LegalConsultation consultation = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "درخواست مشاوره یافت نشد"));
        if (consultation.getAttachmentStoredName() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "فایل پیوستی برای این درخواست وجود ندارد");
        }
        Path file = attachmentsRoot.resolve(consultation.getAttachmentStoredName()).normalize();
        if (!file.startsWith(attachmentsRoot) || !Files.exists(file)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "فایل پیوست یافت نشد");
        }
        try {
            Resource resource = new UrlResource(file.toUri());
            String contentType = consultation.getAttachmentContentType();
            if (contentType == null || contentType.isBlank()) {
                contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
            }
            String encodedName = URLEncoder.encode(
                    consultation.getAttachmentFileName() == null ? "attachment" : consultation.getAttachmentFileName(),
                    StandardCharsets.UTF_8
            ).replace("+", "%20");
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedName)
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(resource);
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در دریافت فایل پیوست", ex);
        }
    }

    private LegalConsultation saveConsultation(ConsultationRequest request, MultipartFile file) {
        LegalConsultation entity = new LegalConsultation();
        entity.setTrackingCode(generateTrackingCode());
        entity.setFullName(request.fullName().trim());
        entity.setCompanyName(request.companyName() == null ? null : request.companyName().trim());
        entity.setPhoneNumber(request.phoneNumber().trim());
        entity.setEmail(request.email().trim());
        entity.setPracticeArea(request.practiceArea().trim());
        entity.setUrgency(
                request.urgency() == null || request.urgency().isBlank()
                        ? "NORMAL"
                        : request.urgency().trim().toUpperCase(Locale.ROOT)
        );
        entity.setPreferredLawyerId(request.preferredLawyerId());
        entity.setPreferredLawyerName(resolveLawyerName(request.preferredLawyerId(), request.preferredLawyerName()));
        entity.setQuestion(request.question().trim());
        entity.setStatus("PENDING");

        if (file != null && !file.isEmpty()) {
            String originalName = file.getOriginalFilename() == null ? "document.pdf" : Paths.get(file.getOriginalFilename()).getFileName().toString();
            String ext = extractExtension(originalName);
            if (!ALLOWED_EXTENSIONS.contains(ext)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "فرمت فایل پیوست مجاز نیست. فرمت‌های مجاز: PDF، Word، تصویر یا TXT"
                );
            }
            String storedName = "case-" + UUID.randomUUID() + ext;
            Path target = attachmentsRoot.resolve(storedName).normalize();
            if (!target.startsWith(attachmentsRoot)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "مسیر فایل نامعتبر است");
            }
            try {
                Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException ex) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در ذخیره فایل پیوست", ex);
            }
            entity.setAttachmentFileName(originalName);
            entity.setAttachmentStoredName(storedName);
            entity.setAttachmentContentType(file.getContentType());
            entity.setAttachmentSizeBytes(file.getSize());
        }

        return repository.save(entity);
    }

    private String resolveLawyerName(Long preferredLawyerId, String fallbackName) {
        if (preferredLawyerId == null) {
            return fallbackName == null || fallbackName.isBlank() ? null : fallbackName.trim();
        }
        try {
            Map<String, Object> lawyer = restClient.get()
                    .uri("http://LAWYER-SERVICE/api/lawyers/{id}", preferredLawyerId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});
            if (lawyer != null && lawyer.get("fullName") instanceof String name && !name.isBlank()) {
                return name;
            }
        } catch (Exception ignored) {
            // Fallback to caller-provided name if lawyer-service is temporarily unavailable
        }
        return fallbackName == null || fallbackName.isBlank() ? null : fallbackName.trim();
    }

    private static void validateTextFields(
            String fullName,
            String phoneNumber,
            String email,
            String practiceArea,
            String question
    ) {
        if (fullName == null || fullName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "نام و نام خانوادگی الزامی است");
        }
        if (phoneNumber == null || phoneNumber.trim().length() < 7) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "شماره تماس معتبر وارد کنید");
        }
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ایمیل معتبر وارد کنید");
        }
        if (practiceArea == null || practiceArea.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "موضوع حقوقی را انتخاب کنید");
        }
        if (question == null || question.trim().length() < 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "شرح سوال حقوقی باید حداقل ۱۰ کاراکتر باشد");
        }
    }

    private static String generateTrackingCode() {
        int code = 10000 + RANDOM.nextInt(90000);
        return "DRB-" + code;
    }

    private static String extractExtension(String filename) {
        int idx = filename.lastIndexOf('.');
        return idx < 0 ? "" : filename.substring(idx).toLowerCase(Locale.ROOT);
    }
}
