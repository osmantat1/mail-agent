package com.havsan.mailagent.controller;

import com.havsan.mailagent.model.Email;
import com.havsan.mailagent.repository.DraftRepository;
import com.havsan.mailagent.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 📊 StatsController — /api/stats istatistik endpoint'i.
 */
@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class StatsController {

    private final EmailRepository emailRepository;
    private final DraftRepository draftRepository;

    /** GET /api/stats → Özet istatistikler */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "totalEmails", emailRepository.count(),
                "skipped", emailRepository.countByStatus(Email.EmailStatus.ATLANDI),
                "sent", emailRepository.countByStatus(Email.EmailStatus.GONDERILDI),
                "rejected", emailRepository.countByStatus(Email.EmailStatus.REDDEDILDI),
                "pendingDrafts", draftRepository.findByApprovedAtIsNullOrderByCreatedAtDesc().size()));
    }
}
