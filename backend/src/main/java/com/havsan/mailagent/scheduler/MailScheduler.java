package com.havsan.mailagent.scheduler;

import com.havsan.mailagent.service.GmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * ⏰ MailScheduler — Belirli aralıklarla mail kutusu kontrol eder.
 *
 * @Component  → Spring bu sınıfı bir bileşen olarak tanır.
 * @Scheduled  → Belirtilen cron ifadesine göre metodu otomatik çalıştırır.
 *               application.properties'teki app.mail.check.cron değerini kullanır.
 *
 * Cron formatı: "saniye dakika saat gün ay haftanın_günü"
 * Örnek: "0 0 * / 4 * * *" → her 4 saatte bir, saat başında çalışır
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class MailScheduler {

    private final GmailService gmailService;

    /**
     * Ana mail kontrol döngüsü.
     * Cron değeri application.properties'ten okunur (dinamik ayar için).
     *
     * fixedDelayString yerine cron kullandık çünkü cron daha esnek:
     * - Belirli saatlerde çalıştırılabilir
     * - Settings tablosundan okunarak dinamik hale getirilebilir
     */
    @Scheduled(cron = "${app.mail.check.cron:0 0 */4 * * *}")
    public void checkEmails() {
        log.info("⏰ [{}] Mail kontrolü başlıyor...", LocalDateTime.now());
        try {
            gmailService.fetchNewEmails();
            log.info("✅ Mail kontrolü tamamlandı.");
        } catch (Exception e) {
            log.error("❌ Mail kontrolü sırasında hata: {}", e.getMessage(), e);
            // TODO (Adım 5): Dashboard bildirim servisini çağır
        }
    }
}
