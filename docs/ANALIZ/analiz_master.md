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

## 🔄 Round 2/10 | Tamamlanma: 12/12 → Yeni Sorular: 0/8 (%60)

---

### 🎯 BÖLÜM E — E-posta İçeriği ve Yanıt Kalitesi

- [ ] **S13. Agent kimliğiyle mi yanıt versin, yoksa sizin adınıza mı?**
  - A) "Bu mesaj Havsan Robotik AI Asistanı tarafından oluşturulmuştur." notu ile
  - B) Sanki Osman Bey yazmış gibi (AI belli olmayacak)
  <!-- YANIT:  -->

- [ ] **S14. Şirket hakkında agent'a ne bilgi verelim?**
  Yanıtlar doğru olsun diye agent'ın şirket hakkında bilmesi gerekenler:
  Ürünler, hizmetler, iletişim bilgileri, sık sorulan sorular gibi. Kısaca anlatır mısınız?
  <!-- YANIT:  -->

- [ ] **S15. Yanıtı onaylamak için nasıl bir arayüz ister misiniz?**
  - A) Web dashboard üzerinden (tarayıcıda onay butonu)
  - B) E-posta ile (taslak size gelsin, siz "Gönder" deyin)
  - C) Her ikisi de
  <!-- YANIT:  -->

---

### 🧱 BÖLÜM F — Teknik Detaylar

- [ ] **S16. Veritabanı tercihınız?**
  Logları ve taslakları nerede saklayalım?
  - A) **Supabase** (havsan.cloud — PostgreSQL) → HAVSAN altyapısı
  - B) **SQLite** (Lokal dosya, basit) → Öğrenme için ideal
  <!-- YANIT:  -->

- [ ] **S17. Google Workspace hesabınız var mı?**
  `osman.tat@havsanrobotik.com.tr` adresi Google Workspace üzerinde mi çalışıyor? (Evet/Hayır)
  Bu, Gmail API erişimini nasıl kuracağımızı belirliyor.
  <!-- YANIT:  -->

- [ ] **S18. Projeyi nerede çalıştıracaksınız?**
  - A) Kendi bilgisayarınızda (Local) — Her kapattığınızda durur
  - B) **Coolify** sunucusunda (havsan.cloud) — 7/24 çalışır, önerilen
  - C) Önce local, sonra deploy
  <!-- YANIT:  -->

---

### 🎨 BÖLÜM G — Dashboard Tasarımı

- [ ] **S19. Dashboard'da ne görmek istiyorsunuz?**
  Öncelik sırasıyla listeleyin. Örnek:
  - Onay bekleyen taslaklar
  - İşlenen e-posta geçmişi
  - Agent durumu (aktif/pasif)
  - İstatistikler (kaç mail işlendi, kaçı atlandı)
  <!-- YANIT:  -->

- [ ] **S20. Dashboard'ın görsel tarzı?**
  Renk tercihi, tema (koyu/açık), varsa ilham aldığınız bir site/uygulama var mı?
  <!-- YANIT:  -->

---

## 📋 Çıkarılan Kararlar (Round 1'den)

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

---
*Son Güncelleme: 27.02.2026 | Round 1 tamamlandı (12/12) | Round 2 başlatıldı*
