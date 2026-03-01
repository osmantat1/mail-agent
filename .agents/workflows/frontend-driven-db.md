---
version: 3.1.6
description: '[v3.1.6] frontend-driven-db - Frontend Mock verilerinden DB Şeması ve Seed verisi üretme iş akışı.'
---
# 🚀 Frontend-Driven DB Evolution Workflow

Bu iş akışı, Frontend mock verileri üzerinden Veritabanı (DB) şeması ve seed verilerinin otomatik olarak evrilmesini yönetir.

## 📝 Adım 1: Mock Veri Oluşturma
Kullanıcı `frontend/src/mocks/` klasöründe yeni bir JSON veya TS dosyası oluşturduğunda veya güncellediğinde:
1. Dosya içeriğini analiz et.
2. Veri yapılarını (Keys) ve tiplerini (Types) çıkar.

## 🏗️ Adım 2: DB Şeması Üretimi / Güncelleme
Analiz edilen yapıya göre `database/schema/` altındaki ilgili SQL/ORM dosyasını oluştur veya güncelle:
- **Tablo İsmi**: Dosya isminden türetilir (örn: `users.json` -> `users` tablosu).
- **Kolonlar**: JSON anahtarlarından türetilir.
- **Veri Tipleri**: 
    - `string` -> `VARCHAR(255)` / `TEXT`
    - `number` -> `INT` / `DECIMAL`
    - `boolean` -> `BOOLEAN`
    - `array/object` -> `JSONB`

## 🌱 Adım 3: Seed Verisi Hazırlama
Mock verideki her kaydı SQL `INSERT` komutlarına dönüştürerek `database/seed/` klasörüne kaydet.

## 🔄 Adım 4: Senkronizasyon ve Kayıt
1. Değişikliği `database/changelog.md` dosyasına "Frontend-Driven Update" etiketiyle logla.
2. Kullanıcıya: "Mock veriye göre DB şemasını ve seed verilerini güncelledim. `database/` klasörünü kontrol etmek ister misiniz?" diye sor.

---
## 🛡️ Kurallar
- Frontend tipleri ile DB tipleri %100 tutarlı olmalıdır.
- Her şema değişikliği mutlaka `changelog.md`'ye işlenmelidir.
- Mevcut verileri bozmamak için `ALTER TABLE` mantığı önceliklendirilmelidir.
