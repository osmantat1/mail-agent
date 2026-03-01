package com.havsan.mailagent.controller;

import com.havsan.mailagent.model.Draft;
import com.havsan.mailagent.model.Email;
import com.havsan.mailagent.repository.DraftRepository;
import com.havsan.mailagent.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 🔌 DraftController — /api/drafts endpoint'leri.
 * Taslak onay, red ve düzenleme işlemlerini yönetir.
 */
@RestController
@RequestMapping("/api/drafts")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class DraftController {

    private final DraftRepository draftRepository;
    private final EmailRepository emailRepository;

    /** GET /api/drafts → Onay bekleyen taslaklar */
    @GetMapping
    public ResponseEntity<List<Draft>> getPendingDrafts() {
        return ResponseEntity.ok(draftRepository.findByApprovedAtIsNullOrderByCreatedAtDesc());
    }

    /** GET /api/drafts/{id} → Tek taslak (düzenleme için) */
    @GetMapping("/{id}")
    public ResponseEntity<Draft> getDraft(@PathVariable Long id) {
        return draftRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** PUT /api/drafts/{id} → Taslak metnini güncelle (editörden) */
    @PutMapping("/{id}")
    public ResponseEntity<Draft> updateDraft(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return draftRepository.findById(id).map(draft -> {
            draft.setEditedText(body.get("editedText"));
            return ResponseEntity.ok(draftRepository.save(draft));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/drafts/{id}/approve → Onayla ve maili gönder */
    @PostMapping("/{id}/approve")
    public ResponseEntity<String> approveDraft(@PathVariable Long id) {
        return draftRepository.findById(id).map(draft -> {
            draft.setApprovedAt(LocalDateTime.now());
            draft.setSentAt(LocalDateTime.now());
            draftRepository.save(draft);

            // Email durumunu güncelle
            Email email = draft.getEmail();
            email.setStatus(Email.EmailStatus.GONDERILDI);
            emailRepository.save(email);

            // TODO (Adım 3): GmailService.sendEmail() buradan çağrılacak
            return ResponseEntity.ok("Taslak onaylandı. Mail gönderimi Adım 3'te aktif olacak.");
        }).orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/drafts/{id}/reject → Reddet */
    @PostMapping("/{id}/reject")
    public ResponseEntity<String> rejectDraft(@PathVariable Long id) {
        return draftRepository.findById(id).map(draft -> {
            Email email = draft.getEmail();
            email.setStatus(Email.EmailStatus.REDDEDILDI);
            emailRepository.save(email);
            draftRepository.delete(draft);
            return ResponseEntity.ok("Taslak reddedildi.");
        }).orElse(ResponseEntity.notFound().build());
    }
}
