package com.havsan.mailagent.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 📨 Email Entity — emails tablosunu temsil eder.
 *
 * @Entity → Bu sınıf bir JPA varlığıdır (veritabanı tablosuna karşılık gelir)
 * @Table → Hangi tabloya bağlı olduğunu belirtir
 * @Data → Lombok: otomatik getter, setter, equals, hashCode, toString
 * @NoArgsConstructor → Lombok: parametresiz constructor (JPA gerektirir)
 */
@Entity
@Table(name = "emails")
@Data
@NoArgsConstructor
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "gmail_id", unique = true, nullable = false)
    private String gmailId; // Gmail'in kendi mesaj ID'si (tekrar işlemeyi önler)

    @Column(name = "sender")
    private String sender; // gönderen@mail.com

    @Column(name = "subject", length = 500)
    private String subject; // Konu başlığı

    @Column(name = "body", columnDefinition = "TEXT")
    private String body; // Mail içeriği (düz metin)

    @Column(name = "received_at")
    private LocalDateTime receivedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private EmailStatus status = EmailStatus.BEKLIYOR;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * E-posta durumları.
     * BEKLIYOR → Analiz edildi, taslak yazıldı
     * ATLANDI → Agent bu maile yanıt vermiyor
     * GONDERILDI → Onaylandı ve gönderildi
     * REDDEDILDI → Osman Bey reddetti
     * HATA → Gönderim sırasında hata oluştu
     */
    public enum EmailStatus {
        BEKLIYOR, ATLANDI, GONDERILDI, REDDEDILDI, HATA
    }
}
