package com.daryaban.maritime.lawyer.config;

import com.daryaban.maritime.lawyer.model.Lawyer;
import com.daryaban.maritime.lawyer.repository.LawyerRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LawyerDataSeeder {

    @Bean
    CommandLineRunner seedLawyers(LawyerRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            Lawyer l1 = new Lawyer();
            l1.setFullName("دکتر بهرام سهرابی");
            l1.setEnglishName("Dr. Bahram Sohrabi");
            l1.setTitle("شریک مدیریتی و داور ارشد حقوق دریایی");
            l1.setSpecialization("توقیف کشتی، داوری بین‌المللی LMAA و دعاوی مالکیت شناورها");
            l1.setBarLicenseNumber("پروانه پایه یک دادگستری ۰۴۸۱۲ | عضو انجمن داوران دریایی لندن");
            l1.setYearsOfExperience(24);
            l1.setProfileImageUrl("/images/lawyers/lawyer-1.jpg");
            l1.setShortBio("بیش از دو دهه راهبری پرونده‌های توقیف فوری کشتی، دعاوی مالکیت ناوگان و داوری‌های کلان دریایی در بنادر خلیج فارس و لندن.");
            l1.setFullBiography("دکتر بهرام سهرابی بنیان‌گذار و شریک مدیریتی موسسه حقوقی دریابان است که با بیش از ۲۴ سال تجربه تخصصی در دعاوی دریایی و بازرگانی بین‌المللی، وکالت مالکان کشتی، خطوط کشتیرانی کانتینری و شرکت‌های نفتی و لجستیکی را بر عهده داشته است. وی تاکنون در بیش از ۹۰ پرونده توقیف و فک توقیف اضطراری کشتی در بنادر شهید رجایی، بوشهر، عسلویه و چابهار دفاع موفق ارائه کرده و به عنوان داور مرضی‌الطرفین در اختلافات چارترپارتی شناخته می‌شود.");
            l1.setEducation("دکتری حقوق دریایی (Ph.D.) از دانشگاه ساوت‌همپتون بریتانیا؛ کارشناسی ارشد حقوق تجارت بین‌الملل دانشگاه تهران");
            l1.setLanguages("فارسی، انگلیسی، عربی");
            l1.setJurisdictions("محاکم دریایی بندرعباس و تهران، دیوان داوری لندن (LMAA)، مرکز داوری دبی (DIAC)");
            l1.setEmail("b.sohrabi@daryaban-law.ir");
            l1.setPhoneExtension("داخلی ۱۰۱");
            l1.setFeatured(true);
            l1.setDisplayOrder(1);
            l1.setNotableCases(List.of(
                    "فک توقیف اضطراری کشتی فله‌بر ۶۵٬۰۰۰ تنی در بندر شهید رجایی ظرف ۴۸ ساعت با صدور ضمانت‌نامه کلوپ P&I",
                    "وکالت موفق مالک کشتی در پرونده داوری LMAA به ارزش ۱۸ میلیون دلار بابت خسارت موتور و تاخیر تحویل",
                    "ابطال مطالبه دمیوریج ۴.۲ میلیون دلاری ناشی از فورس ماژور بندری در محاکم تجدیدنظر دریایی"
            ));
            l1.setCertifications(List.of(
                    "عضو کانون وکلای دادگستری مرکز",
                    "داور رسمی مرکز داوری اتاق بازرگانی ایران",
                    "عضو وابسته انجمن داوران دریایی لندن (LMAA)"
            ));
            l1.setPracticeTags(List.of("توقیف کشتی", "داوری بین‌المللی", "قراردادهای ناوگان"));

            Lawyer l2 = new Lawyer();
            l2.setFullName("دکتر مهسا فرهادی");
            l2.setEnglishName("Dr. Mahsa Farhadi");
            l2.setTitle("شریک ارشد و مدیر دپارتمان بیمه دریایی و کلوپ‌های P&I");
            l2.setSpecialization("بیمه بدنه و ماشین‌آلات (H&M)، کلوپ‌های P&I و خسارت مشترک");
            l2.setBarLicenseNumber("پروانه پایه یک دادگستری ۰۷۲۴۵ | مشاور حقوقی بیمه‌های دریایی");
            l2.setYearsOfExperience(18);
            l2.setProfileImageUrl("/images/lawyers/lawyer-2.jpg");
            l2.setShortBio("متخصص برجسته در حل‌وفصل دعاوی بیمه‌نامه‌های P&I، تنظیم و بازبینی خسارت همگانی (General Average) و مسئولیت متصدی حمل.");
            l2.setFullBiography("دکتر مهسا فرهادی سرپرستی بخش بیمه دریایی و حوادث ناوگان را در موسسه دریابان بر عهده دارد. تمرکز اصلی ایشان بر دعاوی پیچیده خسارت بار، تصادم، نجات دریایی (Salvage) و مذاکره با بیمه‌گران بین‌المللی و کلوپ‌های عضو گروه بین‌المللی P&I برای صدور Letter of Undertaking (LOU) جهت جلوگیری از توقیف شناورها است.");
            l2.setEducation("دکتری حقوق خصوصی دانشگاه شهید بهشتی؛ دوره تخصصی حقوق بیمه دریایی موسسه مطالعات دریایی روتردام");
            l2.setLanguages("فارسی، انگلیسی");
            l2.setJurisdictions("دادگاه‌های حقوقی تهران و بنادر جنوبی، محاکم بیمه و مراجع داوری ICC");
            l2.setEmail("m.farhadi@daryaban-law.ir");
            l2.setPhoneExtension("داخلی ۱۰۲");
            l2.setFeatured(true);
            l2.setDisplayOrder(2);
            l2.setNotableCases(List.of(
                    "مدیریت حقوقی پرونده خسارت مشترک (General Average) محموله کانتینری به ارزش ۲۴ میلیون دلار بر مبنای قواعد یورک-آنتورپ",
                    "اخذ غرامت کامل بیمه بدنه و ماشین‌آلات پس از آتش‌سوزی موتورخانه شناور تجاری در آب‌های خلیج فارس",
                    "کاهش ۶۵ درصدی مطالبات خسارت رطوبت و فساد محموله غلات با استناد به استثنائات قواعد لاهه-ویزبی"
            ));
            l2.setCertifications(List.of(
                    "وکیل پایه یک دادگستری",
                    "گواهینامه تخصصی تعدیل خسارت دریایی (Average Adjuster)",
                    "مدرس مدعو حقوق حمل‌ونقل و بیمه دریایی"
            ));
            l2.setPracticeTags(List.of("بیمه دریایی", "کلوپ P&I", "خسارت مشترک"));

            Lawyer l3 = new Lawyer();
            l3.setFullName("کاپیتان رضا کیانی");
            l3.setEnglishName("Capt. Reza Kiani, Esq.");
            l3.setTitle("شریک و مدیر بخش حوادث دریایی، تصادم و نجات");
            l3.setSpecialization("تصادم کشتی‌ها، به گل نشستن، آلودگی نفتی و دعاوی فنی دریانوردی");
            l3.setBarLicenseNumber("پروانه پایه یک دادگستری ۰۶۱۹۰ | گواهینامه فرماندهی نامحدود کشتیرانی");
            l3.setYearsOfExperience(21);
            l3.setProfileImageUrl("/images/lawyers/lawyer-3.jpg");
            l3.setShortBio("ترکیب کم‌نظیر تجربه فرماندهی کشتی‌های اقیانوس‌پیما و وکالت دادگستری در تحلیل جعبه‌سیاه (VDR) و دعاوی تصادم دریایی.");
            l3.setFullBiography("کاپیتان وکیل رضا کیانی پیش از ورود به عرصه وکالت تخصصی دریایی، سال‌ها به عنوان فرمانده کشتی‌های کانتینری و نفت‌کش فعالیت کرده است. این پیشینه عملیاتی در کنار دانش عمیق حقوق دریایی، توانمندی بی‌رقیبی در بازسازی سوانح دریایی، بررسی داده‌های VDR و AIS، دفاع در برابر دعاوی آلودگی زیست‌محیطی و قراردادهای نجات LOF فراهم آورده است.");
            l3.setEducation("کارشناسی ارشد حقوق دریایی دانشگاه علامه طباطبایی؛ دانش‌آموخته علوم دریایی و ناوبری");
            l3.setLanguages("فارسی، انگلیسی، روسی");
            l3.setJurisdictions("دادسرا و محاکم تخصصی بنادر جنوبی و شمالی، کمیسیون‌های بررسی سوانح سازمان بنادر");
            l3.setEmail("r.kiani@daryaban-law.ir");
            l3.setPhoneExtension("داخلی ۱۰۳");
            l3.setFeatured(true);
            l3.setDisplayOrder(3);
            l3.setNotableCases(List.of(
                    "تبرئه کامل فرمانده و مالک کشتی تجاری از اتهام تقصیر در سانحه تصادم شبانه تنگه هرمز بر پایه داده‌های VDR",
                    "دفاع حقوقی و فنی در پرونده نجات دریایی (Salvage) شناور دچار نقص رانش در دریای عمان",
                    "رفع اثر از جریمه‌های سنگین آلودگی دریایی و توافق فنی با مرجع بندری"
            ));
            l3.setCertifications(List.of(
                    "وکیل پایه یک دادگستری",
                    "کارشناس رسمی سوانح و حوادث دریایی",
                    "دارنده گواهینامه Master Mariner"
            ));
            l3.setPracticeTags(List.of("حوادث دریایی", "تصادم و نجات", "مقررات بنادر"));

            Lawyer l4 = new Lawyer();
            l4.setFullName("دکتر سارا نبوی");
            l4.setEnglishName("Dr. Sara Nabavi");
            l4.setTitle("شریک دپارتمان چارترپارتی و تجارت بین‌الملل دریایی");
            l4.setSpecialization("قراردادهای اجاره کشتی (Time & Voyage Charter)، دمیوریج و اعتبارات اسنادی");
            l4.setBarLicenseNumber("پروانه پایه یک دادگستری ۰۹۳۱۱ | عضو اتاق بازرگانی بین‌المللی (ICC)");
            l4.setYearsOfExperience(14);
            l4.setProfileImageUrl("/images/lawyers/lawyer-4.jpg");
            l4.setShortBio("تنظیم و حل‌وفصل اختلافات قراردادهای چارترپارتی، زمان توقف و دمیوریج، تحویل بدون بارنامه اصلی و داوری تجاری.");
            l4.setFullBiography("دکتر سارا نبوی هدایت تیم قراردادهای کشتیرانی و تجارت بین‌الملل را بر عهده دارد. ایشان در مذاکره و تنظیم قراردادهای اجاره زمانی و سفری، حل اختلافات محاسبه Laytime و Demurrage، پرونده‌های تحویل کالا با Letter of Indemnity (LOI) و تعارض قوانین در حمل‌ونقل چندوجهی تخصص ویژه دارد.");
            l4.setEducation("دکتری حقوق بین‌الملل خصوصی دانشگاه تهران؛ LL.M. حقوق بازرگانی دریایی از دانشگاه ملی سنگاپور");
            l4.setLanguages("فارسی، انگلیسی، فرانسوی");
            l4.setJurisdictions("دیوان داوری ICC، محاکم بازرگانی ایران، مرکز داوری سنگاپور (SCMA)");
            l4.setEmail("s.nabavi@daryaban-law.ir");
            l4.setPhoneExtension("داخلی ۱۰۴");
            l4.setFeatured(true);
            l4.setDisplayOrder(4);
            l4.setNotableCases(List.of(
                    "طراحی ساختار حقوقی و قرارداد اجاره زمانی (Time Charter) ناوگان ۵ فروندی حمل کانتینر و مواد پتروشیمی",
                    "استرداد خسارت ۳.۶ میلیون دلاری بابت نقض شرط بندر امن (Safe Port Warranty)",
                    "حل‌وفصل داوری بین‌المللی اختلاف بارنامه و تحویل کالا بدون ارائه اصل B/L"
            ));
            l4.setCertifications(List.of(
                    "عضو کانون وکلای دادگستری",
                    "مشاور تایید شده قراردادهای اینکوترمز و اعتبارات اسنادی UCP 600"
            ));
            l4.setPracticeTags(List.of("چارترپارتی", "اسناد حمل و بارنامه", "دمیوریج"));

            Lawyer l5 = new Lawyer();
            l5.setFullName("امیرحسین پارسایی");
            l5.setEnglishName("Amirhossein Parsaei, LL.M.");
            l5.setTitle("مشاور ارشد دعاوی بندری، بارنامه و حقوق گمرکی");
            l5.setSpecialization("اختلافات تخلیه و بارگیری، کسر تخلیه، متروکه و ترخیص کالاهای رسوبی");
            l5.setBarLicenseNumber("پروانه پایه یک دادگستری ۱۱۲۰۸");
            l5.setYearsOfExperience(13);
            l5.setProfileImageUrl("/images/lawyers/lawyer-5.jpg");
            l5.setShortBio("پاسخگویی سریع در پرونده‌های کسر تخلیه، آسیب کانتینری، دعاوی ترمینال‌های بندری و رفع موانع حقوقی کالاهای وارداتی.");
            l5.setFullBiography("امیرحسین پارسایی تمرکز حرفه‌ای خود را بر دعاوی روزمره خطوط کشتیرانی، شرکت‌های فورواردر (Freight Forwarders)، نمایندگان کشتیرانی و صاحبان کالا در بنادر ایران معطوف کرده است. وی نماینده حقوقی چندین خط حمل‌ونقل منطقه‌ای در دعاوی توقف کانتینر (Container Detention) و اختلافات اپراتورهای ترمینال بوده است.");
            l5.setEducation("کارشناسی ارشد حقوق تجارت و حمل‌ونقل دریایی دانشگاه شیراز");
            l5.setLanguages("فارسی، انگلیسی، ترکی");
            l5.setJurisdictions("محاکم عمومی و دیوان عدالت اداری، هیئت‌های حل اختلاف گمرکی و بندری");
            l5.setEmail("a.parsaei@daryaban-law.ir");
            l5.setPhoneExtension("داخلی ۱۰۵");
            l5.setFeatured(false);
            l5.setDisplayOrder(5);
            l5.setNotableCases(List.of(
                    "توقف عملیات حراج و ضبط قانونی محموله صنعتی به ارزش ۹ میلیون دلار در گمرک بندرعباس",
                    "اخذ رای قطعی وصول مطالبات دتینشن کانتینری برای نماینده خط کشتیرانی بین‌المللی",
                    "دفاع موفق در بیش از ۴۰ پرونده کسر تخلیه و اختلاف وزن باسکول بندری"
            ));
            l5.setCertifications(List.of(
                    "وکیل پایه یک دادگستری",
                    "متخصص دعاوی امور گمرکی و ترانزیت بین‌المللی"
            ));
            l5.setPracticeTags(List.of("اسناد حمل و بارنامه", "مقررات بنادر", "توقیف کشتی"));

            Lawyer l6 = new Lawyer();
            l6.setFullName("مریم شریعتی");
            l6.setEnglishName("Maryam Shariati, LL.M.");
            l6.setTitle("مشاور ارشد قراردادهای ساخت کشتی، رهن دریایی و MARPOL");
            l6.setSpecialization("ساخت و تعمیرات کشتی، رهن و خرید و فروش شناور و مقررات زیست‌محیطی IMO");
            l6.setBarLicenseNumber("پروانه پایه یک دادگستری ۱۲۵۰۴");
            l6.setYearsOfExperience(11);
            l6.setProfileImageUrl("/images/lawyers/lawyer-6.jpg");
            l6.setShortBio("مشاوره تخصصی در خرید و فروش ناوگان (MOA)، رهن دریایی، قراردادهای یارد کشتی‌سازی و انطباق با کنوانسیون‌های IMO.");
            l6.setFullBiography("مریم شریعتی مشاوره پروژه‌های سرمایه‌گذاری ناوگان، تنظیم قراردادهای خرید و فروش کشتی بر اساس فرم‌های استاندارد Saleform، ثبت رهن دریایی (Maritime Mortgage)، تامین مالی کشتی و انطباق حقوقی با الزامات زیست‌محیطی کنوانسیون‌های MARPOL و SOLAS را راهبری می‌کند.");
            l6.setEducation("کارشناسی ارشد حقوق دریایی و انرژی دانشگاه خوارزمی؛ پژوهشگر مهمان حقوق محیط زیست دریایی");
            l6.setLanguages("فارسی، انگلیسی");
            l6.setJurisdictions("سازمان بنادر و دریانوردی، دفاتر ثبت شناورها و محاکم تجاری");
            l6.setEmail("m.shariati@daryaban-law.ir");
            l6.setPhoneExtension("داخلی ۱۰۶");
            l6.setFeatured(false);
            l6.setDisplayOrder(6);
            l6.setNotableCases(List.of(
                    "تنظیم قرارداد خرید و انتقال پرچم دو فروند شناور تدارکاتی فراساحلی (Offshore Supply Vessels)",
                    "تدوین ساختار رهن دریایی و تضامین بانکی پروژه ساخت شناور در یارد صنعتی جنوب کشور",
                    "مشاوره انطباق ناوگان با الزامات کاهش گوگرد سوخت دریایی (IMO 2020)"
            ));
            l6.setCertifications(List.of(
                    "وکیل پایه یک دادگستری",
                    "مشاور قراردادهای ساخت و تامین مالی شناورها"
            ));
            l6.setPracticeTags(List.of("قراردادهای ناوگان", "مقررات بنادر", "بیمه دریایی"));

            repository.saveAll(List.of(l1, l2, l3, l4, l5, l6));
        };
    }
}
