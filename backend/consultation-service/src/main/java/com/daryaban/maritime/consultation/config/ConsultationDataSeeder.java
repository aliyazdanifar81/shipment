package com.daryaban.maritime.consultation.config;

import com.daryaban.maritime.consultation.model.LegalConsultation;
import com.daryaban.maritime.consultation.repository.LegalConsultationRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConsultationDataSeeder {

    @Bean
    CommandLineRunner seedConsultations(LegalConsultationRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            LegalConsultation c1 = new LegalConsultation();
            c1.setTrackingCode("DRB-48210");
            c1.setFullName("مهندس آرش تهرانی");
            c1.setCompanyName("شرکت کشتیرانی خلیج نیلگون");
            c1.setPhoneNumber("09123456789");
            c1.setEmail("a.tehrani@nilgongulf.ir");
            c1.setPracticeArea("توقیف و آزادسازی کشتی");
            c1.setUrgency("EMERGENCY_VESSEL_ARREST");
            c1.setPreferredLawyerId(1L);
            c1.setPreferredLawyerName("دکتر بهرام سهرابی");
            c1.setQuestion("کشتی فله‌بر تحت اجاره زمانی ما در بندر شهید رجایی با ادعای کسر تخلیه قرار تامین خواسته دریافت کرده است. چه مدارکی برای فک توقیف فوری با ضمانت‌نامه کلوپ P&I نیاز داریم؟");
            c1.setStatus("ANSWERED");
            c1.setAssignedExpertName("دکتر بهرام سهرابی");
            c1.setExpertReply("با توجه به فوریت موضوع، اصل ضمانت‌نامه بانکی یا توافق‌نامه LOU تاییدشده به همراه رونوشت قرارداد چارترپارتی و صورت‌جلسه تخلیه (Outturn Report) برای ثبت درخواست فک توقیف در شعبه ویژه دریایی بندرعباس کافی است. همکاران بندری ما آماده اقدام فوری هستند.");

            LegalConsultation c2 = new LegalConsultation();
            c2.setTrackingCode("DRB-51904");
            c2.setFullName("فرهاد مظفری");
            c2.setCompanyName("بازرگانی فرابر جنوب");
            c2.setPhoneNumber("09171122334");
            c2.setEmail("f.mozafari@farabar-south.com");
            c2.setPracticeArea("اختلاف بارنامه و خسارت کالا");
            c2.setUrgency("URGENT");
            c2.setPreferredLawyerId(4L);
            c2.setPreferredLawyerName("دکتر سارا نبوی");
            c2.setQuestion("در تحویل ۱۲ کانتینر تجهیزات صنعتی از بندر جبل‌علی به بوشهر، ۴ کانتینر دچار آب‌خوردگی شده است. خط کشتیرانی به بند Clean on Board استناد می‌کند. مهلت قانونی طرح دعوا چقدر است؟");
            c2.setStatus("IN_REVIEW");
            c2.setAssignedExpertName("دکتر سارا نبوی");
            c2.setExpertReply("پرونده در حال بررسی تخصصی است؛ لطفا پیش از خروج کانتینرها صورت‌جلسه مشترک سورویور (Joint Survey) را تنظیم و برای بررسی نهایی پیوست نمایید.");

            repository.saveAll(List.of(c1, c2));
        };
    }
}
