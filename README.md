# 📧 Mail Agent

> Gelen e-postaları AI ile analiz eden, proje talepleri için taslak hazırlayan ve web dashboard üzerinden onay alarak gönderen otonom e-posta asistanı.

## 🏗️ Tech Stack

| Katman | Teknoloji |
|--------|-----------|
| Backend | Java 17 + Spring Boot |
| Frontend | Next.js + shadcn/ui |
| Veritabanı | PostgreSQL 16 |
| AI | Google Gemini API |
| Mail | Gmail API (OAuth 2.0) |

## 🚀 Hızlı Başlangıç

### 1. Ortam değişkenlerini ayarla

```bash
cp .env.example .env
# .env dosyasını düzenleyip değerleri doldur
```

### 2. Docker Compose ile başlat

```bash
docker compose up --build
```

### 3. Servislere eriş

- **Dashboard (Frontend):** http://localhost:3000
- **API (Backend):** http://localhost:8080
- **Veritabanı:** localhost:5432

## 📁 Klasör Yapısı

```
mail-agent/
├── backend/          # Java Spring Boot
├── frontend/         # Next.js
├── docs/             # Analiz ve belgeler
├── docker-compose.yml
├── .env.example
└── README.md
```

## 📚 Belgeler

- [Gereksinim Analizi](./docs/ANALIZ/gereksinim_analizi.md)
- [Analiz Master](./docs/ANALIZ/analiz_master.md)
