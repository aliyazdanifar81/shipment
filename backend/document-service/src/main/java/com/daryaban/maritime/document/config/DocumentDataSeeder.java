package com.daryaban.maritime.document.config;

import com.daryaban.maritime.document.model.LegalDocument;
import com.daryaban.maritime.document.repository.LegalDocumentRepository;
import com.daryaban.maritime.document.util.PdfBuilderUtil;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DocumentDataSeeder {

    @Bean
    CommandLineRunner seedDocuments(
            LegalDocumentRepository repository,
            @Value("${app.storage.documents-dir:./uploads/documents}") String documentsDir
    ) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            Path dir = Paths.get(documentsDir).toAbsolutePath().normalize();
            Files.createDirectories(dir);

            saveSeedDocument(
                    repository, dir,
                    "قانون دریایی ایران (مجموعه مواد ناظر بر کشتی، رهن، حمل‌ونقل و تصادم)",
                    "قوانین داخلی",
                    "مصوب ۱۳۴۳/۰۶/۲۹ (۱۹۴ ماده)",
                    1343,
                    "فارسی / مرجع داخلی",
                    "متن ساختاریافته و راهنمای مواد کلیدی قانون دریایی ایران شامل تابعیت و ثبت کشتی، حقوق ممتاز و رهن دریایی، مسئولیت متصدی حمل در بارنامه و قواعد تصادم و نجات دریایی.",
                    "iranian-maritime-code-1343.pdf",
                    true,
                    "Iranian Maritime Code (1964 / 1343 SH)",
                    "Ref: Official Gazette 1343/06/29 - 194 Articles",
                    List.of(
                            "Chapter 1: Vessel Nationality, Registration, Flag & Port Authority Supervision",
                            "Chapter 2: Maritime Liens, Ship Mortgages & Priority of Claims (Arts. 29-41)",
                            "Chapter 3: Master & Crew Duties, Logbook & Navigational Responsibility",
                            "Chapter 4: Carriage of Goods by Sea, Bill of Lading & Carrier Liability (Arts. 52-64)",
                            "Chapter 5: Charter Parties (Voyage & Time Charter), Laytime & Demurrage",
                            "Chapter 6: Collision at Sea, Salvage Operations & General Average",
                            "Note: Upload full official Persian PDF scans directly through the Document Bank."
                    )
            );

            saveSeedDocument(
                    repository, dir,
                    "قواعد لاهه-ویزبی (پروتکل بروکسل اصلاحی کنوانسیون بارنامه دریایی)",
                    "کنوانسیون‌های بین‌المللی",
                    "Hague-Visby Rules 1968 / SDR Protocol 1979",
                    1979,
                    "انگلیسی / بین‌المللی",
                    "مرجع بین‌المللی حقوق متصدی حمل و صاحب کالا در بارنامه‌های دریایی شامل استاندارد مراقبت معقول، استثنائات ۱۷گانه مسئولیت، محدودیت مسئولیت و مرور زمان یک‌ساله.",
                    "hague-visby-rules-consolidated.pdf",
                    true,
                    "The Hague-Visby Rules - Carriage of Goods by Sea",
                    "Ref: Brussels Protocol 1968 & SDR Protocol 1979",
                    List.of(
                            "Article III(1): Carrier due diligence to make the ship seaworthy before voyage.",
                            "Article III(6): One-year time bar for cargo loss or damage claims.",
                            "Article IV(2): Catalogue of carrier immunities (navigational error, fire, perils of sea).",
                            "Article IV(5): Limitation of liability (666.67 SDR per package or 2 SDR per kg).",
                            "Article X: Scope of application to Bills of Lading issued in Contracting States."
                    )
            );

            saveSeedDocument(
                    repository, dir,
                    "کنوانسیون بین‌المللی توقیف کشتی ۱۹۵۲ و ۱۹۹۹ (Ship Arrest Conventions)",
                    "کنوانسیون‌های بین‌المللی",
                    "Brussels 1952 & Geneva 1999 Arrest Convention",
                    1999,
                    "دوزبانه (مرجع بین‌المللی)",
                    "فهرست کامل ادعاهای دریایی مجاز برای توقیف احتیاطی شناور، توقیف کشتی خواهر (Sister Ship Arrest) و ضوابط فک توقیف در قبال تضمین کافی.",
                    "international-ship-arrest-convention.pdf",
                    true,
                    "International Convention on the Arrest of Ships",
                    "Ref: Geneva Arrest Convention 1999 & Brussels 1952",
                    List.of(
                            "Article 1: Closed list of Maritime Claims authorizing vessel arrest.",
                            "Article 2: Powers of Arrest & judicial authority of coastal port courts.",
                            "Article 3: Exercise of right of arrest against vessel and Sister Ships.",
                            "Article 4: Release from arrest upon provision of satisfactory security / P&I LOU.",
                            "Article 6: Protection of owners and charterers against wrongful arrest."
                    )
            );

            saveSeedDocument(
                    repository, dir,
                    "قواعد یورک-آنتورپ ۲۰۲۴ درباره خسارت مشترک (General Average)",
                    "قواعد تجاری و بیمه",
                    "York-Antwerp Rules (CMI)",
                    2024,
                    "انگلیسی / مرجع بیمه",
                    "دستورالعمل بین‌المللی تعدیل و تسهیم زیان‌های ناشی از فداکاری یا هزینه‌های فوق‌العاده برای نجات کشتی و محموله در سفر دریایی.",
                    "york-antwerp-rules-general-average.pdf",
                    false,
                    "York-Antwerp Rules - General Average Principles",
                    "Ref: Comite Maritime International (CMI)",
                    List.of(
                            "Rule A: Definition of a General Average act - intentional, reasonable, common safety.",
                            "Rule C: Only losses and expenses directly consequential on the GA act are allowed.",
                            "Rule VI: Salvage remuneration allowed in General Average under defined conditions.",
                            "Rule XVII: Contributory values calculated on net value of ship, cargo & freight.",
                            "Rule XXII: Treatment of cash deposits and Average Guarantees."
                    )
            );

            saveSeedDocument(
                    repository, dir,
                    "آیین‌نامه ایمنی دریانوردی، تخلیه و بارگیری بنادر و کنوانسیون MARPOL",
                    "مقررات بنادر و دریانوردی",
                    "IMO MARPOL 73/78 & Port Safety Code",
                    1402,
                    "فارسی / مقررات بندری",
                    "ضوابط عملیاتی ورود و خروج شناورها در اسکله‌ها، مسئولیت‌های زیست‌محیطی جلوگیری از آلودگی آب‌های بندری و جرایم تخلیه مواد زائد نفتی.",
                    "port-safety-and-marpol-guidelines.pdf",
                    false,
                    "Port Safety Operations & MARPOL Compliance Guide",
                    "Ref: IMO MARPOL 73/78 & Port Operations Standards",
                    List.of(
                            "Annex I: Prevention of pollution by oil and oily bilge water discharges.",
                            "Annex VI: Prevention of air pollution & IMO 2020 0.50% sulphur cap.",
                            "Port Terminal Rules: Berth safety, Notice of Readiness & stevedore liability.",
                            "Emergency Reporting: Mandatory coastal authority notification within 2 hours."
                    )
            );
        };
    }

    private void saveSeedDocument(
            LegalDocumentRepository repository,
            Path dir,
            String title,
            String category,
            String referenceNumber,
            Integer publicationYear,
            String language,
            String description,
            String filename,
            boolean featured,
            String pdfTitle,
            String pdfRef,
            List<String> pdfLines
    ) throws IOException {
        Path filePath = dir.resolve(filename).normalize();
        PdfBuilderUtil.writeSimplePdf(filePath, pdfTitle, pdfRef, pdfLines);

        LegalDocument doc = new LegalDocument();
        doc.setTitle(title);
        doc.setCategory(category);
        doc.setReferenceNumber(referenceNumber);
        doc.setPublicationYear(publicationYear);
        doc.setLanguage(language);
        doc.setDescription(description);
        doc.setOriginalFileName(filename);
        doc.setStoredFileName(filename);
        doc.setContentType("application/pdf");
        doc.setFileSizeBytes(Files.size(filePath));
        doc.setDownloadCount(0L);
        doc.setFeatured(featured);
        repository.save(doc);
    }
}
