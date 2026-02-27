# 📧 Mail Agent — Gereksinim Analizi
> **Durum:** ✅ Analiz tamamlandı | 50/50 soru yanıtlandı | Geliştirmeye hazır
> **Tarih:** 27.02.2026 | **Yetkili:** Osman Tat

---

## 1. 🎯 Projenin Amacı

**Mail Agent**, Osman Tat'ın `osman.tat@havsanrobotik.com.tr` adresine gelen e-postaları yapay zeka ile analiz eden, proje talepleri için taslak yanıtlar hazırlayan ve bu taslakları bir web dashboard üzerinden onay alarak gönderen otonom bir e-posta asistanı sistemidir.

### Temel Akış
```
Gmail'de yeni mail
      ↓
Gemini analiz eder → Proje maili mi?
      ↓                    ↓
   EVET                  HAYIR
      ↓                    ↓
Taslak yazar          DB: ATLANDI
      ↓
Dashboard'da görünür
      ↓
Osman Bey Düzenler → Onaylar → Gönderilir
```

---

## 2. 🏗️ Sistem Mimarisi

### Tech Stack

| Katman | Teknoloji | Versiyon |
|--------|-----------|----------|
| Backend / Agent | Java Spring Boot | Java 17 |
| Frontend / Dashboard | Next.js + shadcn/ui | Latest |
| Veritabanı | PostgreSQL | Docker container |
| AI Motoru | Google Gemini API | Mevcut hesap |
| Mail API | Gmail API (OAuth 2.0) | Google Workspace |
| Container | Docker Compose | — |

### Docker Servis Yapısı

```yaml
services:
  backend:   # Spring Boot  → port 8080
  frontend:  # Next.js      → port 3000
  db:        # PostgreSQL   → port 5432
```

### Mono-Repo Klasör Yapısı

```
mail-agent/
├── backend/
│   └── src/main/java/com/havsan/mailagent/
│       ├── controller/   → EmailController.java, DraftController.java
│       ├── service/      → GmailService.java, GeminiService.java, DraftService.java
│       ├── repository/   → EmailRepository.java, DraftRepository.java
│       ├── model/        → Email.java, Draft.java
│       ├── config/       → GmailConfig.java, GeminiConfig.java
│       └── scheduler/    → MailScheduler.java
├── frontend/
│   └── src/
│       ├── app/
│       │   ├── page.tsx            → / (Dashboard)
│       │   ├── drafts/page.tsx     → /drafts
│       │   ├── history/page.tsx    → /history
│       │   └── settings/page.tsx   → /settings
│       ├── components/
│       │   ├── DraftEditor.tsx     → Metin editörü
│       │   ├── EmailTable.tsx      → Geçmiş tablosu
│       │   └── StatsCard.tsx       → İstatistik kartları
│       └── lib/
│           └── api.ts              → API çağrıları
└── docker-compose.yml
```

---

## 3. 📬 Agent Davranışı

### E-Posta Analiz Kuralları

**Yanıt verilecek (taslak hazırlanacak):**
- ✅ Proje talepleri
- ✅ İş birliği teklifleri
- ✅ Teknik sorular

**Atlanan (loglanacak):**
- ❌ Otomatik bildirimler / bültenler
- ❌ Spam
- ❌ Fiyat teklifi istekleri
- ❌ `bilgi@havsanrobotik.com.tr`'ye gönderilen genel sorular

### Kontrol Sıklığı (Dinamik)

| Durum | Frekans | Cron |
|-------|---------|------|
| Gemini token tüketimi uygunsa | **Saatte 1** | `0 * * * *` |
| Gemini token tüketimi yüksekse | **4 saatte 1** | `0 */4 * * *` |
> 💡 Ayarlar sayfasından (`/settings`) değiştirilebilir.

### Gemini System Prompt

```
Sen Havsan Robotik şirketinin e-posta asistanısın.
Görevin: Gelen e-postayı analiz et ve şu kararı ver:

1. YANIT_GEREK: E-posta bir proje talebi, iş birliği teklifi veya
   teknik soru içeriyorsa → Türkçe/İngilizce kurumsal taslak yaz.

2. ATLA: Otomatik bildirim, bülten, spam, fiyat teklifi isteği
   veya genel bilgi sorusuysa → ATLA.

Yanıt yazarken:
- Dili otomatik algıla (TR/EN)
- "Sayın [Ad]" ile başla
- Havsan Robotik'i yapay zeka & robotik şirketi olarak tanıt
- İmza: Osman Tat | Havsan Robotik | Developer | osman.tat@havsanrobotik.com.tr
```

### E-Posta İmzası

```
Saygılarımla,
Osman Tat
Havsan Robotik | Developer
osman.tat@havsanrobotik.com.tr
```

---

## 4. 🖥️ Dashboard (Next.js)

### Sayfalar ve İşlevler

| Sayfa | URL | İçerik |
|-------|-----|--------|
| Ana Sayfa | `/` | İstatistik kartları, agent durumu |
| Taslaklar | `/drafts` | Bekleyen taslaklar listesi |
| Geçmiş | `/history` | Tüm işlenmiş mailler |
| Ayarlar | `/settings` | Agent aktif/pasif, kontrol süresi |

### Taslak Onay Akışı (`/drafts`)

```
Taslak listesi → Taslağı seç
                     ↓
              [Düzenle Butonu]
                     ↓
              Metin editörü açılır (DraftEditor.tsx)
              Osman Bey metni düzenler
                     ↓
              [Onayla]      [Reddet]
                 ↓               ↓
          Mail gönderilir    Taslak silinir
          DB: GONDERILDI     DB: REDDEDILDI
```

### Görsel Tasarım
- **Tema:** Koyu (Dark Mode)
- **Renkler:** Siyah ağırlıklı
- **Stil:** Notion benzeri minimalist
- **UI Kütüphanesi:** shadcn/ui

---

## 5. 🔌 REST API Endpoint'leri (Spring Boot)

| Method | Endpoint | Açıklama |
|--------|----------|----------|
| `GET` | `/api/emails` | Tüm mailleri listele |
| `GET` | `/api/drafts` | Onay bekleyen taslaklar |
| `GET` | `/api/drafts/{id}` | Tek taslağı getir |
| `PUT` | `/api/drafts/{id}` | Taslağı güncelle (editörden) |
| `POST` | `/api/drafts/{id}/approve` | Onayla ve gönder |
| `POST` | `/api/drafts/{id}/reject` | Reddet |
| `GET` | `/api/stats` | İstatistikler |
| `PUT` | `/api/settings` | Agent ayarlarını güncelle |

---

## 6. 🗄️ Veritabanı Şeması (PostgreSQL)

### `emails` Tablosu
```sql
CREATE TABLE emails (
    id          BIGSERIAL PRIMARY KEY,
    gmail_id    VARCHAR(255) UNIQUE NOT NULL,
    sender      VARCHAR(255),
    subject     VARCHAR(500),
    body        TEXT,
    received_at TIMESTAMP,
    status      VARCHAR(50),   -- BEKLIYOR | ATLANDI | GONDERILDI | REDDEDILDI
    created_at  TIMESTAMP DEFAULT NOW()
);
```

### `drafts` Tablosu
```sql
CREATE TABLE drafts (
    id           BIGSERIAL PRIMARY KEY,
    email_id     BIGINT REFERENCES emails(id),
    draft_text   TEXT,         -- Gemini'nin yazdığı
    edited_text  TEXT,         -- Osman Bey'in düzenlediği
    approved_at  TIMESTAMP,
    sent_at      TIMESTAMP,
    created_at   TIMESTAMP DEFAULT NOW()
);
```

---

## 7. 🔐 Güvenlik

| Konu | Karar |
|------|-------|
| Dashboard Auth | **API key** — `X-API-KEY` header |
| Gmail Erişimi | OAuth 2.0 — Google Workspace |
| CORS | `localhost:3000` → `localhost:8080` |
| Config Yönetimi | `.env.local` (Next.js) + `application.properties` (Spring Boot) |

### Ortam Değişkenleri

```properties
# Spring Boot — application.properties
GEMINI_API_KEY=
GMAIL_CLIENT_ID=
GMAIL_CLIENT_SECRET=
GMAIL_REFRESH_TOKEN=
SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/mailagent
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
API_KEY=                      # Dashboard auth

# Next.js — .env.local
NEXT_PUBLIC_API_URL=http://localhost:8080
API_KEY=
```

---

## 8. 🛡️ Hata Yönetimi

| Hata | Davranış |
|------|----------|
| Gmail API erişim hatası | Dashboard'da bildirim göster + DB'ye logla |
| Gemini API erişim hatası | Dashboard'da bildirim göster + DB'ye logla |
| Mail gönderme hatası | Taslak durumu HATA olarak işaretle, bildirim göster |

---

## 9. 🚀 Geliştirme Sırası (10 Adım)

```
Adım 1  → Docker Compose + PostgreSQL kurulumu
Adım 2  → Spring Boot iskelet projesi (Maven / pom.xml)
Adım 3  → Gmail API OAuth 2.0 kurulumu (GmailConfig.java)
Adım 4  → GmailService.java (mail okuma)
Adım 5  → GeminiService.java (prompt analizi, taslak yazımı)
Adım 6  → MailScheduler.java (@Scheduled — dinamik cron)
Adım 7  → REST API endpoint'leri (Controller + Service + Repository)
Adım 8  → Next.js iskelet + shadcn/ui kurulumu
Adım 9  → Dashboard sayfaları (/, /drafts, /history, /settings)
Adım 10 → API key auth entegrasyonu + Test
```

---

## 10. ✅ Onaylanan Kararlar Özeti

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta | `osman.tat@havsanrobotik.com.tr` |
| 2 | Backend | Java 17 + Spring Boot |
| 3 | Frontend | Next.js + shadcn/ui |
| 4 | Veritabanı | PostgreSQL (Docker) |
| 5 | AI | Google Gemini |
| 6 | Mail API | Gmail API + OAuth 2.0 |
| 7 | Kontrol | Dinamik: 1 saat (token uygunsa) / 4 saat |
| 8 | Dil | Otomatik TR/EN |
| 9 | Taslak akışı | Düzenle → Onayla → Gönder |
| 10 | Auth | API key |
| 11 | Repo | Mono-repo |
| 12 | Çalışma | Lokal Docker Compose |

---

*Oluşturulma: 27.02.2026 | Tüm gereksinimler 8 round / 50 soru ile belirlendi.*
*Sonraki adım: Adım 1'den başlayarak geliştirmeye geçiş.*
