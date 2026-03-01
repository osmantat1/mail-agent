package com.havsan.mailagent.service;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.havsan.mailagent.model.Email;
import com.havsan.mailagent.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/**
 * 📬 GmailService — Gmail API ile e-posta okuma ve gönderme.
 *
 * @Service → Spring bu sınıfı bir servis bileşeni olarak tanır ve
 *          ihtiyaç duyulan yerlere otomatik enjekte eder (DI).
 *
 * @Slf4j → Lombok: log.info(), log.error() gibi metodları otomatik ekler.
 *
 *        TODO (Adım 3): Gmail API OAuth 2.0 entegrasyonu burada yapılacak.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class GmailService {

    private final EmailRepository emailRepository;
    private static final String APPLICATION_NAME = "Havsan Mail Agent";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();

    @Value("${gmail.client.id}")
    private String clientId;

    @Value("${gmail.client.secret}")
    private String clientSecret;

    @Value("${gmail.refresh.token}")
    private String refreshToken;

    @Value("${gmail.user}")
    private String userEmail;

    /**
     * Gmail Servis objesini oluşturur (Refresh Token ile).
     */
    private Gmail getGmailService() throws GeneralSecurityException, IOException {
        final var httpTransport = GoogleNetHttpTransport.newTrustedTransport();

        // Refresh token ile credential oluştur
        Credential credential = new GoogleCredential.Builder()
                .setTransport(httpTransport)
                .setJsonFactory(JSON_FACTORY)
                .setClientSecrets(clientId, clientSecret)
                .build()
                .setRefreshToken(refreshToken);

        return new Gmail.Builder(httpTransport, JSON_FACTORY, credential)
                .setApplicationName(APPLICATION_NAME)
                .build();
    }


    /**
     * Gelen kutusundaki okunmamış mailleri çeker.
     * (Adım 3'te implemente edilecek)
     */
    public void fetchNewEmails() {
        log.info("📬 Gmail API: Yeni mailler kontrol ediliyor...");
        try {
            Gmail service = getGmailService();

            // Okunmamış mesajları listele
            // q: is:unread
            ListMessagesResponse response = service.users().messages().list("me")
                    .setQ("is:unread")
                    .execute();

            List<Message> messages = response.getMessages();
            if (messages == null || messages.isEmpty()) {
                log.info("📭 Yeni mail yok.");
                return;
            }

            log.info("📬 {} adet yeni mail bulundu.", messages.size());

            for (Message msg : messages) {
                // Mesaj detayını al (full format) -> snippet, payload, headers
                Message fullMsg = service.users().messages().get("me", msg.getId())
                        .setFormat("full")
                        .execute();
                
                processEmail(fullMsg);
            }

        } catch (Exception e) {
            log.error("❌ Gmail fetch hatası: {}", e.getMessage(), e);
        }
    }

    /**
     * Tek bir maili işler ve veritabanına kaydeder.
     */
    private void processEmail(Message message) {
        String msgId = message.getId();

        // Zaten veritabanında var mı?
        if (emailRepository.findByGmailId(msgId).isPresent()) {
            log.info("⚠️ Mail zaten işlenmiş: {}", msgId);
            return;
        }

        // Başlıkları (Subject, From) bul
        String subject = "";
        String sender = "";
        
        List<com.google.api.services.gmail.model.MessagePartHeader> headers = message.getPayload().getHeaders();
        if (headers != null) {
            for (var header : headers) {
                if ("Subject".equalsIgnoreCase(header.getName())) {
                    subject = header.getValue();
                } else if ("From".equalsIgnoreCase(header.getName())) {
                    sender = header.getValue();
                }
            }
        }
        
        // Snippet (kısa içerik)
        String snippet = message.getSnippet();

        // Tarih (InternalDate -> ms cinsinden)
        long internalDate = message.getInternalDate();
        LocalDateTime receivedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(internalDate), ZoneId.systemDefault());

        log.info("📩 Yeni mail alındı: [From: {}] [Subject: {}]", sender, subject);

        // DB Kayıt
        Email email = new Email();
        email.setGmailId(msgId);
        email.setSender(sender);
        email.setSubject(subject);
        email.setBody(snippet); // TODO: Full body parse edilmeli
        email.setReceivedAt(receivedAt);
        email.setStatus(Email.EmailStatus.BEKLIYOR);
        
        emailRepository.save(email);
        log.info("✅ Mail DB'ye kaydedildi (ID: {}). Analiz bekleniyor.", email.getId());

        // Mark as read? (Opsiyonel: remove label 'UNREAD')
        // ...
    }

    /**
     * Verilen taslak metni ile belirtilen adrese mail gönderir.
     * (Adım 3'te implemente edilecek)
     */
    public void sendEmail(String to, String subject, String body) {
        log.info("📤 Mail gönderiliyor → {}: {} (Adım 3'te aktif olacak)", to, subject);
        // TODO: Gmail API send implementasyonu
    }
}
