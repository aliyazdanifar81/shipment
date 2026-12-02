package com.daryaban.maritime.lawyer.controller;

import com.daryaban.maritime.lawyer.dto.LawyerRequest;
import com.daryaban.maritime.lawyer.dto.LawyerResponse;
import com.daryaban.maritime.lawyer.model.Lawyer;
import com.daryaban.maritime.lawyer.repository.LawyerRepository;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/lawyers")
public class LawyerController {

    private static final Set<String> ALLOWED_IMAGE_EXTENSIONS = Set.of(".jpg", ".jpeg", ".png", ".webp");

    private final LawyerRepository lawyerRepository;
    private final Path photoStorageRoot;

    public LawyerController(
            LawyerRepository lawyerRepository,
            @Value("${app.storage.lawyer-photos-dir:./uploads/lawyers}") String photoDir
    ) {
        this.lawyerRepository = lawyerRepository;
        this.photoStorageRoot = Paths.get(photoDir).toAbsolutePath().normalize();
    }

    @PostConstruct
    void initStorage() throws IOException {
        Files.createDirectories(photoStorageRoot);
    }

    @GetMapping
    public List<LawyerResponse> listLawyers(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String tag
    ) {
        String query = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);
        String tagFilter = tag == null ? "" : tag.trim().toLowerCase(Locale.ROOT);

        return lawyerRepository.findAllByOrderByDisplayOrderAscIdAsc().stream()
                .filter(lawyer -> query.isEmpty()
                        || containsIgnoreCase(lawyer.getFullName(), query)
                        || containsIgnoreCase(lawyer.getEnglishName(), query)
                        || containsIgnoreCase(lawyer.getSpecialization(), query)
                        || containsIgnoreCase(lawyer.getTitle(), query)
                        || containsIgnoreCase(lawyer.getShortBio(), query))
                .filter(lawyer -> tagFilter.isEmpty()
                        || lawyer.getPracticeTags().stream()
                                .anyMatch(t -> t.toLowerCase(Locale.ROOT).contains(tagFilter)))
                .map(LawyerResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public LawyerResponse getLawyer(@PathVariable Long id) {
        Lawyer lawyer = lawyerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "وکیل مورد نظر یافت نشد"));
        return LawyerResponse.from(lawyer);
    }

    @PostMapping
    public ResponseEntity<LawyerResponse> createLawyer(@Valid @RequestBody LawyerRequest request) {
        Lawyer lawyer = new Lawyer();
        applyRequest(lawyer, request);
        Lawyer saved = lawyerRepository.save(lawyer);
        return ResponseEntity.status(HttpStatus.CREATED).body(LawyerResponse.from(saved));
    }

    @PutMapping("/{id}")
    public LawyerResponse updateLawyer(@PathVariable Long id, @Valid @RequestBody LawyerRequest request) {
        Lawyer lawyer = lawyerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "وکیل مورد نظر یافت نشد"));
        applyRequest(lawyer, request);
        return LawyerResponse.from(lawyerRepository.save(lawyer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLawyer(@PathVariable Long id) {
        if (!lawyerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "وکیل مورد نظر یافت نشد");
        }
        lawyerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(value = "/{id}/photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public LawyerResponse uploadPhoto(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        Lawyer lawyer = lawyerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "وکیل مورد نظر یافت نشد"));

        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "فایل تصویر انتخاب نشده است");
        }

        String originalName = file.getOriginalFilename() == null ? "avatar.jpg" : file.getOriginalFilename();
        String extension = extractExtension(originalName);
        if (!ALLOWED_IMAGE_EXTENSIONS.contains(extension)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "فرمت تصویر باید JPG، PNG یا WebP باشد");
        }

        String storedFileName = "lawyer-" + id + "-" + UUID.randomUUID().toString().substring(0, 8) + extension;
        Path target = photoStorageRoot.resolve(storedFileName).normalize();
        if (!target.startsWith(photoStorageRoot)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "مسیر فایل نامعتبر است");
        }

        try {
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در ذخیره تصویر پروفایل", ex);
        }

        lawyer.setProfileImageUrl("/api/lawyers/photos/" + storedFileName);
        return LawyerResponse.from(lawyerRepository.save(lawyer));
    }

    @GetMapping("/photos/{filename}")
    public ResponseEntity<Resource> servePhoto(@PathVariable String filename) {
        Path file = photoStorageRoot.resolve(filename).normalize();
        if (!file.startsWith(photoStorageRoot) || !Files.exists(file)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "تصویر یافت نشد");
        }

        try {
            Resource resource = new UrlResource(file.toUri());
            String contentType = Files.probeContentType(file);
            if (contentType == null) {
                contentType = MediaType.IMAGE_JPEG_VALUE;
            }
            return ResponseEntity.ok()
                    .header(HttpHeaders.CACHE_CONTROL, "public, max-age=86400")
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(resource);
        } catch (MalformedURLException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "تصویر یافت نشد", ex);
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در خواندن تصویر", ex);
        }
    }

    private void applyRequest(Lawyer lawyer, LawyerRequest request) {
        lawyer.setFullName(request.fullName().trim());
        lawyer.setEnglishName(request.englishName() == null ? null : request.englishName().trim());
        lawyer.setTitle(request.title().trim());
        lawyer.setSpecialization(request.specialization().trim());
        lawyer.setBarLicenseNumber(request.barLicenseNumber());
        lawyer.setYearsOfExperience(request.yearsOfExperience());
        if (request.profileImageUrl() != null && !request.profileImageUrl().isBlank()) {
            lawyer.setProfileImageUrl(request.profileImageUrl().trim());
        } else if (lawyer.getProfileImageUrl() == null) {
            lawyer.setProfileImageUrl("/images/lawyers/lawyer-1.jpg");
        }
        lawyer.setShortBio(request.shortBio().trim());
        lawyer.setFullBiography(request.fullBiography().trim());
        lawyer.setEducation(request.education().trim());
        lawyer.setLanguages(request.languages());
        lawyer.setJurisdictions(request.jurisdictions());
        lawyer.setEmail(request.email());
        lawyer.setPhoneExtension(request.phoneExtension());
        lawyer.setFeatured(request.featured() == null ? Boolean.TRUE : request.featured());
        lawyer.setDisplayOrder(request.displayOrder() == null ? 10 : request.displayOrder());
        lawyer.setNotableCases(request.notableCases());
        lawyer.setCertifications(request.certifications());
        lawyer.setPracticeTags(request.practiceTags());
    }

    private static boolean containsIgnoreCase(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }

    private static String extractExtension(String filename) {
        int idx = filename.lastIndexOf('.');
        if (idx < 0) {
            return "";
        }
        return filename.substring(idx).toLowerCase(Locale.ROOT);
    }
}
