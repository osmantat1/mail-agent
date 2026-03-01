package com.havsan.mailagent.repository;

import com.havsan.mailagent.model.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 📦 EmailRepository — emails tablosu için veritabanı işlemleri.
 *
 * JpaRepository<Email, Long> bize otomatik olarak şunları sağlar:
 * - save(email) → kaydet / güncelle
 * - findById(id) → ID ile bul
 * - findAll() → hepsini listele
 * - deleteById(id) → sil
 * - count() → toplam sayı
 * ve daha fazlası...
 */
@Repository
public interface EmailRepository extends JpaRepository<Email, Long> {

    // Gmail ID ile arama (tekrar işlemeyi önlemek için)
    Optional<Email> findByGmailId(String gmailId);

    // Belirli bir duruma göre listeleme
    List<Email> findByStatusOrderByReceivedAtDesc(Email.EmailStatus status);

    // İstatistikler için sayım
    long countByStatus(Email.EmailStatus status);

    // Son N maili getir
    @Query("SELECT e FROM Email e ORDER BY e.receivedAt DESC")
    List<Email> findRecentEmails();
}
