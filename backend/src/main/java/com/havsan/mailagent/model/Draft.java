package com.havsan.mailagent.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 📝 Draft Entity — drafts tablosunu temsil eder.
 * Her draft bir email'e bağlıdır (ManyToOne ilişkisi).
 */
@Entity
@Table(name = "drafts")
@Data
@NoArgsConstructor
public class Draft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @ManyToOne → Birden fazla draft aynı email'e ait olabilir
     * @JoinColumn → Bağlantı email_id kolonu üzerinden
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "email_id", nullable = false)
    private Email email;

    @Column(name = "draft_text", columnDefinition = "TEXT")
    private String draftText; // Gemini'nin oluşturduğu orijinal taslak

    @Column(name = "edited_text", columnDefinition = "TEXT")
    private String editedText; // Osman Bey'in düzenlediği versiyon (varsa)

    @Column(name = "approved_at")
    private LocalDateTime approvedAt; // Onaylanma zamanı

    @Column(name = "sent_at")
    private LocalDateTime sentAt; // Gönderilme zamanı

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Dashboard'da gösterilecek nihai metni döndürür.
     * Düzenleme yapıldıysa editedText, yoksa draftText.
     */
    public String getFinalText() {
        return editedText != null && !editedText.isBlank() ? editedText : draftText;
    }
}
