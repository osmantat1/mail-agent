package com.havsan.mailagent.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 🤖 GeminiService — Google Gemini API ile mail analizi ve taslak üretimi.
 *
 * @Value → application.properties'teki değerleri bu alanlara enjekte eder.
 *        Spring Boot'un dependency injection özelliğidir.
 *
 *        TODO (Adım 4): Gemini API çağrısı burada implemente edilecek.
 */
@Service
@Slf4j
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model:gemini-1.5-flash}")
    private String model;

    /**
     * Sistem prompt — Gemini'ye her mail analizi için verilen talimat.
     * Analiz aşamasında onaylandı (S47).
     */
    private static final String SYSTEM_PROMPT = """
            Sen Havsan Robotik şirketinin e-posta asistanısın.
            Görevin: Gelen e-postayı analiz et ve şu kararı ver:

            1. YANIT_GEREK: E-posta bir proje talebi, iş birliği teklifi veya teknik soru içeriyorsa
               → Türkçe veya İngilizce (gelen maille aynı dilde) kurumsal bir taslak yanıt yaz.

            2. ATLA: Otomatik bildirim, bülten, spam, fiyat teklifi isteği veya genel bilgi sorusuysa
               → sadece ATLA yaz.

            Yanıt yazarken:
            - Dili otomatik algıla (TR veya EN)
            - "Sayın [Ad]" ile başla
            - Havsan Robotik'i yapay zeka ve robotik şirketi olarak kısaca tanıt
            - İmza: Osman Tat | Havsan Robotik | Developer | osman.tat@havsanrobotik.com.tr

            ÇIKTI FORMATI:
            KARAR: YANIT_GEREK veya ATLA
            TASLAK: (sadece YANIT_GEREK ise taslak metni)
            """;

    /**
     * Verilen mail içeriğini analiz eder.
     * 
     * @return "ATLA" veya taslak yanıt metni
     */
    public String analyzeEmail(String sender, String subject, String body) {
        log.info("🤖 Gemini analiz ediliyor → Gönderen: {}, Konu: {}", sender, subject);
        // TODO: Gemini API çağrısı (Adım 4'te implemente edilecek)
        return "TODO: Gemini API";
    }
}
