package com.havsan.mailagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 📧 Mail Agent — Ana Uygulama Sınıfı
 *
 * @SpringBootApplication : Spring Boot uygulamasını başlatır.
 *   Bu anotasyon içinde 3 şey birden var:
 *   - @Configuration   → Spring konfigürasyonu
 *   - @EnableAutoConfiguration → otomatik ayar
 *   - @ComponentScan   → tüm @Service, @Controller vb. sınıfları bulur
 *
 * @EnableScheduling : @Scheduled anotasyonunu aktif eder.
 *   MailScheduler.java içindeki cron job'lar bunu gerektirir.
 */
@SpringBootApplication
@EnableScheduling
public class MailAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(MailAgentApplication.class, args);
    }
}
