package com.havsan.mailagent.repository;

import com.havsan.mailagent.model.Draft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/** 📦 DraftRepository — drafts tablosu için veritabanı işlemleri. */
@Repository
public interface DraftRepository extends JpaRepository<Draft, Long> {

    // Henüz onaylanmamış taslakları getir (approvedAt null = bekliyor)
    List<Draft> findByApprovedAtIsNullOrderByCreatedAtDesc();

    // Belirli bir maile ait taslakları getir
    List<Draft> findByEmailId(Long emailId);
}
