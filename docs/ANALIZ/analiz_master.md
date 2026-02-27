# 📧 Mail Agent — Analiz Master Belgesi
> **HAVSAN İteratif Analiz Sistemi** | Proje: Mail Agent | Yetkili: Osman Bey

---

## 📌 Nasıl Kullanılır?
Aşağıdaki soruların altına şu formatta yanıtınızı yazın:
```
<!-- YANIT: Cevabınız buraya -->
```
Tüm soruları birden yanıtlamak **zorunda değilsiniz**. Kaç tane yanıtlarsanız o kadar ilerleriz.

---

## ✅ TAMAMLANAN SORULAR — Round 1

---

### 🎯 BÖLÜM A — Projenin Amacı ve Kapsamı

- [x] **S1. Hangi e-posta hesabını kullanacaksınız?**
  → **YANIT:** Şirket maili: `osman.tat@havsanrobotik.com.tr`
  *(bilgi@havsanrobotik.com.tr adresine gelen mailleri de kapsıyor — bu adres Osman Bey'e de iletiliyor)*

- [x] **S2. Agent hangi tür e-postalara yanıt versin?**
  → **YANIT:** Hepsine değil — e-postayı LLM analiz edecek. **Soru/bilgi talebi** içeriyorsa yanıtlanacak, **bilgilendirme/otomatik bildirim** ise atlanacak.

- [x] **S3. Agent'ın yanıtları nasıl olsun?**
  → **YANIT:** **B — Taslak hazırlasın**, Osman Bey onaylasın, sonra gönderilsin.

- [x] **S4. Agent kişisel mi kurumsal mı davransın?**
  → **YANIT:** **Kurumsal ve resmi** dil. ("Sayın X" tarzı)

---

### 🔧 BÖLÜM B — Teknik Tercihler

- [x] **S5. Google Cloud / Gemini API hesabınız var mı?**
  → **YANIT:** **Evet** — mevcut hesap kullanılacak.

- [x] **S6. Docker kurulu mu?**
  → **YANIT:** **Kurulu** ✅

- [x] **S7. Geliştirme yöntemi tercihiniz?**
  → **YANIT:** **Node.js + Docker** — Gerçek agent mimarisi kurulacak.

---

### 🤖 BÖLÜM C — Agent Davranışı

- [x] **S8. Agent ne sıklıkta kontrol etsin?**
  → **YANIT:** **Her 5 saatte bir** kontrol edilecek (cron job ile).

- [x] **S9. Özel talimatlar?**
  → **YANIT:** Türkçe e-postalara Türkçe, İngilizce e-postalara İngilizce yanıt verilecek. (Dil otomatik algılanacak)

- [x] **S10. Yanıtsız bırakılacak e-postalar?**
  → **YANIT:** Spam, bültenler, otomatik bildirimler → **atlanacak**. LLM bu ayrımı yapacak.

---

### 📊 BÖLÜM D — Dashboard & Raporlama

- [x] **S11. Dashboard ister misiniz?**
  → **YANIT:** **Evet** — Dashboard olacak.

- [x] **S12. Log tutulsun mu?**
  → **YANIT:** **Evet** — Tüm işlemler loglanacak.

---

## ✅ TAMAMLANAN SORULAR — Round 2 | 20/20 (%100)

---

### 🎯 BÖLÜM E — E-posta İçeriği ve Yanıt Kalitesi

- [x] **S13. Agent kimliğiyle mi yanıt versin, yoksa sizin adınıza mı?**
  → **YANIT:** **B — AI olduğu belli olmayacak.** Yanıtlar sanki Osman Bey yazmış gibi görünecek.

- [x] **S14. Şirket hakkında agent'a ne bilgi verelim?**
  → **YANIT:** **Havsan Robotik** — Yapay zeka ve robotik şirketi. Özel yazılım çözümleri ve yapay zeka eğitimleri veriyor.
  Gelen mailler proje bazlı olabilir → Agent bağlamı anlayacak, taslak hazırlayacak, Osman Bey dashboard'dan onaylayacak.

- [x] **S15. Yanıtı onaylamak için nasıl bir arayüz ister misiniz?**
  → **YANIT:** **A — Web dashboard üzerinden** (tarayıcıda onay butonu)

---

### 🧱 BÖLÜM F — Teknik Detaylar

- [x] **S16. Veritabanı tercihınız?**
  → **YANIT:** **Lokal PostgreSQL** (Docker container içinde çalışacak, Supabase değil)

- [x] **S17. Google Workspace hesabınız var mı?**
  → **YANIT:** **Evet** — `osman.tat@havsanrobotik.com.tr` Google Workspace üzerinde çalışıyor. ✅
  *(Gmail API — OAuth 2.0 ile erişim kurulacak)*

- [x] **S18. Projeyi nerede çalıştıracaksınız?**
  → **YANIT:** **A — Lokal** (kendi bilgisayarında çalışacak)

---

### 🎨 BÖLÜM G — Dashboard Tasarımı

- [x] **S19. Dashboard'da ne görmek istiyorsunuz?**
  → **YANIT:** Onay bekleyen taslaklar → İşlenen e-posta geçmişi → Agent durumu (aktif/pasif) → İstatistikler (kaç mail işlendi, kaçı atlandı)

- [x] **S20. Dashboard'ın görsel tarzı?**
  → **YANIT:** Renk: **Siyah**, Tema: **Koyu (Dark)**, İlham: **Notion** tarzı minimalist, temiz arayüz

---

## 📋 Çıkarılan Kararlar (Round 1 + Round 2 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Onay → Gönder |
| 3 | Dil tonu | Kurumsal, resmi |
| 4 | AI Motoru | Google Gemini (mevcut hesap) |
| 5 | Geliştirme ortamı | Node.js + Docker |
| 6 | Kontrol sıklığı | Her 5 saatte bir |
| 7 | Dil | Otomatik algılama (TR/EN) |
| 8 | Dashboard | Evet |
| 9 | Log sistemi | Evet |
| 10 | Dashboard bölümleri | Taslaklar, Geçmiş, Agent Durumu, İstatistikler |
| 11 | Dashboard teması | Koyu (Dark), Siyah, Notion minimalist tarzı |
| 12 | Agent kimliği | AI belli olmayacak — Osman Bey adına yazar |
| 13 | Şirket bilgisi | Havsan Robotik — YZ & robotik, yazılım, eğitim |
| 14 | Onay arayüzü | Web dashboard — tarayıcıda onay butonu |
| 15 | Veritabanı | Lokal PostgreSQL (Docker container) |
| 16 | E-posta altyapısı | Google Workspace — Gmail API + OAuth 2.0 |
| 17 | Çalıştirma ortamı | Lokal (kendi bilgisayarında) |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 2 **TAMAMLANDI** (20/20) | Round 3 hazırlanıyor...*

## ✅ TAMAMLANAN SORULAR — Round 3 | 7/7 (%100)

---

### 🐳 BÖLÜM H — Docker & Servis Yapısı

- [x] **S21. Projenizde kaç konteyner (servis) olsun istersiniz?**
  → **YANIT:** Planlanan yapı **uygun** — Tech stack detayları Round 4'te netleşecek:
  - `agent` → mail okuma + Gemini analiz + taslak yazma
  - `db` → PostgreSQL (lokal)
  - `dashboard` → web arayüzü (ayrı servis)

- [x] **S22. Agent ile dashboard ayrı mı olsun?**
  → **YANIT:** **B — Ayrı servisler** (ölçeklenebilir mimari)

---

### 🤖 BÖLÜM I — Agent & Prompt Tasarımı

- [x] **S23. Agent bir e-postayı analiz ederken ne düşünmeli?**
  → **YANIT:** Agent **sadece proje ile ilgili maillere** bakacak.
  - `bilgi@havsanrobotik.com.tr`'ye gelen genel bilgi mailleri → **atlanacak**
  - Fiyat teklifi → Osman Bey bakmıyor, kapsam dışı
  - **Proje talepleri** → analiz edilecek, taslak hazırlanacak

- [x] **S24. Taslak e-postanın imzası nasıl olsun?**
  → **YANIT:** Onaylandı ✅
  ```
  Saygılarımla,
  Osman Tat
  Havsan Robotik | Developer
  osman.tat@havsanrobotik.com.tr
  ```

---

### 🔐 BÖLÜM J — Güvenlik & OAuth 2.0

- [x] **S25. Gmail API OAuth 2.0 kurulumu için Google Cloud Console'a erişim var mı?**
  → **YANIT:** **Evet** — Google Cloud Console erişimi mevcut ✅

---

### �️ BÖLÜM K — Veritabanı Şeması

- [x] **S26. E-posta geçmişinde hangi bilgileri görüntülensin?**
  → **YANIT:** Planlanan alanlar **uygun** ✅
  *(Gönderen, konu, tarih, durum, taslak)*

- [x] **S27. İstatistik panelinde hangi rakamlar?**
  → **YANIT:** Planlanan istatistikler **uygun** ✅
  *(Bugün işlenen, yanıtlanan/atlanan oran, mail sayıları)*

---

## 📋 Çıkarılan Kararlar (Round 1 + 2 + 3 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Onay → Gönder |
| 3 | Dil tonu | Kurumsal, resmi |
| 4 | AI Motoru | Google Gemini (mevcut hesap) |
| 5 | Geliştirme ortamı | Node.js + Docker |
| 6 | Kontrol sıklığı | Her 5 saatte bir |
| 7 | Dil | Otomatik algılama (TR/EN) |
| 8 | Dashboard | Evet |
| 9 | Log sistemi | Evet |
| 10 | Dashboard bölümleri | Taslaklar, Geçmiş, Agent Durumu, İstatistikler |
| 11 | Dashboard teması | Koyu (Dark), Siyah, Notion minimalist tarzı |
| 12 | Agent kimliği | AI belli olmayacak — Osman Bey adına yazar |
| 13 | Şirket bilgisi | Havsan Robotik — YZ & robotik, yazılım, eğitim |
| 14 | Onay arayüzü | Web dashboard — tarayıcıda onay butonu |
| 15 | Veritabanı | Lokal PostgreSQL (Docker container) |
| 16 | E-posta altyapısı | Google Workspace — Gmail API + OAuth 2.0 |
| 17 | Çalıştırma ortamı | Lokal (kendi bilgisayarında) |
| 18 | Servis yapısı | 3 ayrı konteyner: agent / db / dashboard |
| 19 | Agent odak alanı | Sadece proje talepleri — genel mailler atlanır |
| 20 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |
| 21 | Google Cloud | Erişim mevcut, OAuth kurulumu yapılacak |
| 22 | DB şeması | Gönderen, konu, tarih, durum, taslak |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 3 **TAMAMLANDI** (7/7) | Round 4 hazırlanıyor...*

---

## ✅ TAMAMLANAN SORULAR — Round 4 | 6/6 (%100)

> ⚡ **Büyük Tech Stack Kararı!** Osman Bey projeyi **Java Spring Boot + Next.js + PostgreSQL** ile yazmak istiyor.

---

### ⚙️ BÖLÜM L — Tech Stack Tercihleri

- [x] **S28. Dashboard frontend'i için hangi framework?**
  → **YANIT:** **Next.js** ⚛️ — Full-stack React, SSR desteği, Notion dark UI için ideal ✅

- [x] **S29. Backend / Agent servisi için hangi framework?**
  → **YANIT:** **Java Spring Boot** ☕ — REST API + `@Scheduled` ile zamanlanmış mail kontrolü
  *(Node.js planı revize edildi — tüm backend Java ile yazılacak)*

---

### 📁 BÖLÜM M — Proje Klasör Yapısı

- [x] **S30. Mono-repo mu, ayrı repo mu?**
  → **YANIT:** **Mono-repo** — `mail-agent/` altında `backend/` + `frontend/` klasörleri ✅

---

### 🌐 BÖLÜM N — API & İletişim

- [x] **S31. Agent ile Dashboard nasıl haberleşsin?**
  → **YANIT:** **REST API** — Spring Boot endpoint sunar, Next.js fetch ile çağırır ✅

---

### 🔑 BÖLÜM O — Ortam Değişkenleri & Gizlilik

- [x] **S32. API anahtarlarını nerede saklayalım?**
  → **YANIT:** İkili yapı:
  - Next.js → `.env.local`
  - Spring Boot → `application.properties` + Docker ortam değişkenleri

- [x] **S33. `.env` / config'de hangi değişkenler olacak?**
  → **YANIT:** Uygun + Spring Boot için güncellendi:
  ```
  GEMINI_API_KEY
  GMAIL_CLIENT_ID / GMAIL_CLIENT_SECRET / GMAIL_REFRESH_TOKEN
  SPRING_DATASOURCE_URL / SPRING_DATASOURCE_USERNAME / SPRING_DATASOURCE_PASSWORD
  NEXT_PUBLIC_API_URL
  ```

---

## 📋 Çıkarılan Kararlar (Round 1–4 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Onay → Gönder |
| 3 | Dil tonu | Kurumsal, resmi |
| 4 | AI Motoru | Google Gemini |
| 5 | **Backend framework** | **Java Spring Boot** ☕ |
| 6 | **Frontend framework** | **Next.js** ⚛️ |
| 7 | **Veritabanı** | **PostgreSQL** (Docker container) |
| 8 | Kontrol sıklığı | Her 5 saatte bir (`@Scheduled`) |
| 9 | Dil | Otomatik algılama (TR/EN) |
| 10 | Dashboard | Evet — Next.js |
| 11 | Log sistemi | Evet |
| 12 | Dashboard bölümleri | Taslaklar, Geçmiş, Agent Durumu, İstatistikler |
| 13 | Dashboard teması | Koyu (Dark), Siyah, Notion minimalist tarzı |
| 14 | Agent kimliği | AI belli olmayacak — Osman Bey adına yazar |
| 15 | Şirket bilgisi | Havsan Robotik — YZ & robotik, yazılım, eğitim |
| 16 | Onay arayüzü | Web dashboard — tarayıcıda onay butonu |
| 17 | E-posta altyapısı | Google Workspace — Gmail API + OAuth 2.0 |
| 18 | Çalıştırma ortamı | Lokal (Docker Compose) |
| 19 | Servis yapısı | 3 container: `backend` (Spring Boot) / `db` / `frontend` (Next.js) |
| 20 | Agent odak alanı | Sadece proje talepleri — genel mailler atlanır |
| 21 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |
| 22 | Repo yapısı | Mono-repo: `backend/` + `frontend/` |
| 23 | Servis iletişimi | REST API (Spring Boot → Next.js) |
| 24 | Config yönetimi | `.env.local` (Next) + `application.properties` (Spring) |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 4 **TAMAMLANDI** (6/6) | Round 5 hazırlanıyor...*

---

## ✅ TAMAMLANAN SORULAR — Round 5 | 5/5 (%100)

---

### 🏗️ BÖLÜM P — Spring Boot Katman Mimarisi

- [x] **S34. Spring Boot katman yapısı uygun mu?**
  → **YANIT:** **Uygun** ✅ (varsayılan kabul)
  ```
  Controller  →  /api/emails, /api/drafts, /api/approve ...
  Service     →  GmailService, GeminiService, DraftService
  Repository  →  EmailRepository, DraftRepository (JPA)
  PostgreSQL  →  emails, drafts tabloları
  ```

- [x] **S35. Gmail API entegrasyonu Spring Boot içinde mi olsun?**
  → **YANIT:** **Evet** — `GmailService.java` sınıfı yazılacak, Java Gmail API client kullanılacak ✅

---

### 📬 BÖLÜM Q — Mail İşleme Akışı

- [x] **S36. Mailları işlerken planlanan akış doğru mu?**
  → **YANIT:** **Uygun** ✅ — 6 adımlı akış onaylandı:
  ```
  1. @Scheduled (her 5 saat) → tetiklenir
  2. Gmail API → yeni mailler çekilir
  3. Gemini API → her mail analiz edilir
  4. Proje maili → taslak → DB: BEKLIYOR | Genel mail → DB: ATLANDI
  5. Dashboard → Osman Bey görür → DÜZENLEr → ONAYLA / REDDET
  6. Onay → Gmail API mail gönderir → DB: GONDERILDI
  ```

---

### 🎨 BÖLÜM R — Next.js Sayfaları & UI

- [x] **S37. Next.js'te hangi sayfalar olsun?**
  → **YANIT:** Planlanan sayfalar + **kritik ek**:
  - `/` → Dashboard (özet istatistikler)
  - `/drafts` → Taslaklar sayfası:
    - **Onayla** butonu
    - **Reddet** butonu
    - ⭐ **Düzenle** butonu → **metin editörü açılır**, Osman Bey taslağı düzenler, sonra gönderir
  - `/history` → İşlenen e-posta geçmişi
  - `/settings` → Agent ayarları

- [x] **S38. Next.js için UI kütüphanesi?**
  → **YANIT:** **A — shadcn/ui** ✅ — Notion benzeri minimal, dark tema için ideal

---

## 📋 Çıkarılan Kararlar (Round 1–5 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Düzenle → Onayla → Gönder |
| 3 | Dil tonu | Kurumsal, resmi |
| 4 | AI Motoru | Google Gemini |
| 5 | **Backend** | **Java Spring Boot** ☕ |
| 6 | **Frontend** | **Next.js + shadcn/ui** ⚛️ |
| 7 | **Veritabanı** | **PostgreSQL** (Docker) |
| 8 | Kontrol sıklığı | Her 5 saatte bir (`@Scheduled`) |
| 9 | Dil | Otomatik algılama (TR/EN) |
| 10 | Dashboard sayfaları | `/` `/drafts` `/history` `/settings` |
| 11 | Taslak akışı | Düzenle → Onayla → Gönder (3 buton) |
| 12 | Dashboard teması | Koyu, Siyah, shadcn/ui minimal |
| 13 | Agent kimliği | AI belli olmayacak — Osman Bey adına |
| 14 | Şirket bilgisi | Havsan Robotik — YZ & robotik, yazılım |
| 15 | E-posta altyapısı | Gmail API + OAuth 2.0 (GmailService.java) |
| 16 | Çalıştırma ortamı | Lokal — Docker Compose |
| 17 | Servis yapısı | backend / db / frontend (3 container) |
| 18 | Agent odak alanı | Sadece proje talepleri |
| 19 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |
| 20 | Repo yapısı | Mono-repo: `backend/` + `frontend/` |
| 21 | Servis iletişimi | REST API |
| 22 | Spring katmanları | Controller → Service → Repository → DB |
| 23 | Mail işleme akışı | 6 adım onaylandı |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 5 **TAMAMLANDI** (5/5) | Round 6 hazırlanıyor...*

---

## ✅ TAMAMLANAN SORULAR — Round 6 | 4/4 (%100)

---

### 🐳 BÖLÜM S — Docker Compose Yapısı

- [x] **S39. docker-compose.yml'daki port ayarları uygun mu?**
  → **YANIT:** **İyi görünüyor** ✅
  - `backend` (Spring Boot) → `8080:8080`
  - `frontend` (Next.js) → `3000:3000`
  - `db` (PostgreSQL) → `5432:5432`

- [x] **S40. Spring Boot hangi Java sürümünü kullansın?**
  → **YANIT:** **Java 17** — LTS, stabil ✅

---

### 📁 BÖLÜM T — Proje Klasör İskeleti

- [x] **S41. Backend klasör yapısı uygun mu?**
  → **YANIT:** **Uygun** ✅
  ```
  com.havsan.mailagent/
  ├── controller/   → EmailController.java, DraftController.java
  ├── service/      → GmailService.java, GeminiService.java, DraftService.java
  ├── repository/   → EmailRepository.java, DraftRepository.java
  ├── model/        → Email.java, Draft.java (JPA entity)
  ├── config/       → GmailConfig.java, GeminiConfig.java
  └── scheduler/    → MailScheduler.java (@Scheduled burası)
  ```

- [x] **S42. Frontend klasör yapısı uygun mu?**
  → **YANIT:** **Uygun** ✅
  ```
  src/
  ├── app/
  │   ├── page.tsx           → / (Dashboard)
  │   ├── drafts/page.tsx    → /drafts (Taslaklar + Düzenle)
  │   ├── history/page.tsx   → /history (Geçmiş)
  │   └── settings/page.tsx  → /settings (Ayarlar)
  ├── components/
  │   ├── DraftEditor.tsx    → Taslak metin editörü
  │   ├── EmailTable.tsx     → Geçmiş tablosu
  │   └── StatsCard.tsx      → İstatistik kartları
  └── lib/
      └── api.ts             → Spring Boot API çağrıları
  ```

---

## 📋 Çıkarılan Kararlar (Round 1–6 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Düzenle → Onayla → Gönder |
| 3 | AI Motoru | Google Gemini |
| 4 | **Backend** | **Java Spring Boot ☕ (Java 17)** |
| 5 | **Frontend** | **Next.js + shadcn/ui ⚛️** |
| 6 | **Veritabanı** | **PostgreSQL 🐘 (Docker)** |
| 7 | Kontrol sıklığı | Her 5 saatte bir (`@Scheduled`) |
| 8 | Dil | Otomatik algılama (TR/EN) |
| 9 | Port dağılımı | 8080 (backend) / 3000 (frontend) / 5432 (db) |
| 10 | Backend paket | `com.havsan.mailagent` |
| 11 | Frontend sayfalar | `/` `/drafts` `/history` `/settings` |
| 12 | Taslak akışı | **Düzenle** + **Onayla** + **Reddet** |
| 13 | Gmail entegrasyonu | `GmailService.java` — Spring Boot içinde |
| 14 | Mail işleme | 6 adımlı onaylı akış |
| 15 | Repo yapısı | Mono-repo: `backend/` + `frontend/` |
| 16 | Servis iletişimi | REST API |
| 17 | Agent kimliği | AI belli olmayacak — Osman Bey adına |
| 18 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 6 **TAMAMLANDI** (4/4) | Round 7 hazırlanıyor...*

---

## ✅ TAMAMLANAN SORULAR — Round 7 | 4/4 (%100)

---

### 🔌 BÖLÜM U — Spring Boot API Endpoint'leri

- [x] **S43. Planlanan API endpoint'leri uygun mu?**
  → **YANIT:** **Uygun** ✅ — 8 endpoint onaylandı:
  ```
  GET    /api/emails               → Tüm mailleri listele (geçmiş)
  GET    /api/drafts               → Onay bekleyen taslaklar
  GET    /api/drafts/{id}          → Tek taslağı getir
  PUT    /api/drafts/{id}          → Taslağı düzenle (editörden)
  POST   /api/drafts/{id}/approve  → Onayla ve gönder
  POST   /api/drafts/{id}/reject   → Reddet
  GET    /api/stats                → İstatistikler
  PUT    /api/settings             → Agent ayarları
  ```

---

### 🗄️ BÖLÜM V — PostgreSQL Tablo Şeması

- [x] **S44. Veritabanı tabloları uygun mu?**
  → **YANIT:** **Uygun** ✅ — `emails` ve `drafts` tabloları onaylandı.

---

### 🔐 BÖLÜM W — Authentication & CORS

- [x] **S45. Dashboard auth?**
  → **YANIT:** **B — Basit API key** olacak.
  Next.js her istekte `X-API-KEY: <key>` header'ı gönderecek, Spring Boot doğrulayacak.

- [x] **S46. CORS ayarları?**
  → **YANIT:** **Uygun** ✅ — `@CrossOrigin(origins = "http://localhost:3000")`

---

## 📋 Çıkarılan Kararlar (Round 1–7 — TAM)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Düzenle → Onayla → Gönder |
| 3 | AI Motoru | Google Gemini |
| 4 | **Backend** | **Java 17 + Spring Boot ☕** |
| 5 | **Frontend** | **Next.js + shadcn/ui ⚛️** |
| 6 | **Veritabanı** | **PostgreSQL 🐘 (Docker)** |
| 7 | Kontrol sıklığı | Her 5 saatte bir (`@Scheduled`) |
| 8 | Dil | Otomatik algılama (TR/EN) |
| 9 | Port dağılımı | 8080 / 3000 / 5432 |
| 10 | API endpoint'leri | 8 endpoint onaylandı |
| 11 | DB tabloları | `emails` + `drafts` — şema onaylandı |
| 12 | Auth | API key (`X-API-KEY` header) |
| 13 | CORS | `localhost:3000` → `localhost:8080` |
| 14 | Taslak akışı | Düzenle + Onayla + Reddet |
| 15 | Gmail entegrasyonu | `GmailService.java` — Spring Boot içinde |
| 16 | Agent kimliği | AI belli olmayacak — Osman Bey adına |
| 17 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |
| 18 | Agent odak | Sadece proje talepleri |

---
*Son Güncelleme: 27.02.2026 | ✅ Round 7 **TAMAMLANDI** (4/4) | Round 8 hazırlanıyor...*

---

## ✅ TAMAMLANAN SORULAR — Round 8 | 4/4 (%100)

---

### 🧠 BÖLÜM X — Gemini System Prompt

- [x] **S47. Agent'a verilecek sistem talimatı taslağı uygun mu?**
  → **YANIT:** **Uygun** ✅ — Aşağıdaki sistem prompt onaylandı:
  ```
  Sen Havsan Robotik şirketinin e-posta asistanısın.
  Görevin: Gelen e-postayı analiz et ve şu kararı ver:

  1. YANIT_GEREK: Proje talebi, iş birliği teklifi veya teknik soru → taslak yaz
  2. ATLA: Spam, bülten, fiyat teklifi, genel bilgi sorusu → atla

  Yanıt yazarken:
  - Dili otomatik algıla (TR/EN)
  - "Sayın [Ad]" ile başla
  - Havsan Robotik → YZ & robotik şirketi olarak tanıt
  - İmza: Osman Tat | Havsan Robotik | Developer
  ```

---

### 🛡️ BÖLÜM Y — Hata Yönetimi

- [x] **S48. API hatalarında ne olsun?**
  → **YANIT:** **B — Bildirim gönder** ✅
  Hata olduğunda dashboard'da bildirim gösterilecek.

---

### 🚀 BÖLÜM Z — Başlangıç Onayı

- [x] **S49. Geliştirme sırası uygun mu?**
  → **YANIT:** **Uygun** ✅ — 10 adımlı sıra onaylandı.

- [x] **S50. Son soru işaretleri?**
  → **YANIT:** ⭐ **Kritik güncelleme — Kontrol sıklığı değişti!**
  - **Hedef:** Her saat kontrolü tercih edilir
  - **Kural:** Gemini API token tüketimi düşükse → **saat başı** (`0 * * * *`)
  - **Kural:** Token tüketimi yüksekse → **4 saatte bir** (`0 */4 * * *`)
  - **Çözüm:** Ayarlar sayfasından dinamik olarak değiştirilebilir `settings` endpoint'i ile

---

## 📋 NİHAİ KARAR TABLOSU — Tüm Roundlar (50/50 Soru)

| # | Karar | Değer |
|---|-------|-------|
| 1 | E-posta hesabı | `osman.tat@havsanrobotik.com.tr` |
| 2 | Yanıt modu | Taslak → Düzenle → Onayla → Gönder |
| 3 | AI Motoru | Google Gemini |
| 4 | **Backend** | **Java 17 + Spring Boot ☕** |
| 5 | **Frontend** | **Next.js + shadcn/ui ⚛️** |
| 6 | **Veritabanı** | **PostgreSQL 🐘 (Docker)** |
| 7 | Kontrol sıklığı | **Dinamik** — Varsayılan: 4 saat, token uygunsa: 1 saat |
| 8 | Dil | Otomatik algılama (TR/EN) |
| 9 | Port dağılımı | 8080 (backend) / 3000 (frontend) / 5432 (db) |
| 10 | API endpoint'leri | 8 endpoint onaylandı |
| 11 | DB tabloları | `emails` + `drafts` — şema onaylandı |
| 12 | Auth | API key (`X-API-KEY` header) |
| 13 | CORS | `localhost:3000` → `localhost:8080` |
| 14 | Taslak akışı | Düzenle + Onayla + Reddet (3 buton) |
| 15 | Gmail entegrasyonu | `GmailService.java` — Spring Boot içinde |
| 16 | Hata yönetimi | Dashboard bildirimi |
| 17 | Gemini prompt | Onaylı sistem talimatı |
| 18 | Agent kimliği | AI belli olmayacak — Osman Bey adına |
| 19 | E-posta imzası | Osman Tat / Havsan Robotik / Developer |
| 20 | Agent odak | Sadece proje talepleri |

---
*Son Güncelleme: 27.02.2026 | ✅ **TÜM ROUNDLAR TAMAMLANDI** (50/50) | gereksinim_analizi.md oluşturuluyor...*


> 🤖 **Bu son teknik round!** Gemini'ye vereceğimiz sistem talimatını ve edge case'leri netleştiriyoruz. Bu round biter bitmez `gereksinim_analizi.md` oluşturabiliriz.
