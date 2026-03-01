package com.havsan.mailagent.controller;

import com.havsan.mailagent.model.Email;
import com.havsan.mailagent.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 🔌 EmailController — /api/emails endpoint'leri.
 *
 * @RestController → @Controller + @ResponseBody birleşimi.
 *                 Metodların döndürdüğü nesneler otomatik JSON'a çevrilir.
 * @RequestMapping → Tüm metodlar /api/emails altında yer alır.
 * @CrossOrigin → Next.js'in localhost:3000'den istek atmasına izin verir.
 */
@RestController
@RequestMapping("/api/emails")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class EmailController {

    private final EmailRepository emailRepository;

    /** GET /api/emails → Tüm mailleri tarihe göre sırala */
    @GetMapping
    public ResponseEntity<List<Email>> getAllEmails() {
        return ResponseEntity.ok(emailRepository.findRecentEmails());
    }

    /** GET /api/emails/{id} → Tek mail */
    @GetMapping("/{id}")
    public ResponseEntity<Email> getEmail(@PathVariable Long id) {
        return emailRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
