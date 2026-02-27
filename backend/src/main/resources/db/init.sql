-- =============================================
-- 📧 Mail Agent — PostgreSQL Başlangıç Şeması
-- Bu dosya docker-compose ilk çalıştığında
-- otomatik olarak çalıştırılır.
-- =============================================

-- E-posta durumları için ENUM
CREATE TYPE email_status AS ENUM (
    'BEKLIYOR',
    'ATLANDI',
    'GONDERILDI',
    'REDDEDILDI',
    'HATA'
);

-- ─────────────────────────────────────────
-- 📨 emails tablosu
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS emails (
    id          BIGSERIAL PRIMARY KEY,
    gmail_id    VARCHAR(255) UNIQUE NOT NULL,  -- Gmail'in kendi mesaj ID'si
    sender      VARCHAR(255),                  -- gönderen@mail.com
    subject     VARCHAR(500),                  -- Konu başlığı
    body        TEXT,                          -- Mail içeriği (plain text)
    received_at TIMESTAMP,                     -- Mailin alınma zamanı
    status      email_status DEFAULT 'BEKLIYOR',
    created_at  TIMESTAMP DEFAULT NOW()
);

-- ─────────────────────────────────────────
-- 📝 drafts tablosu
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS drafts (
    id           BIGSERIAL PRIMARY KEY,
    email_id     BIGINT REFERENCES emails(id) ON DELETE CASCADE,
    draft_text   TEXT,       -- Gemini'nin oluşturduğu orijinal taslak
    edited_text  TEXT,       -- Osman Bey'in düzenlediği versiyon
    approved_at  TIMESTAMP,  -- Onaylanma zamanı
    sent_at      TIMESTAMP,  -- Gönderilme zamanı
    created_at   TIMESTAMP DEFAULT NOW()
);

-- ─────────────────────────────────────────
-- ⚙️ settings tablosu (agent ayarları)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS settings (
    id          BIGSERIAL PRIMARY KEY,
    key         VARCHAR(100) UNIQUE NOT NULL,
    value       TEXT,
    updated_at  TIMESTAMP DEFAULT NOW()
);

-- Varsayılan ayarlar
INSERT INTO settings (key, value) VALUES
    ('agent_active', 'true'),
    ('check_cron', '0 */4 * * *'),
    ('check_interval_hours', '4')
ON CONFLICT (key) DO NOTHING;

-- ─────────────────────────────────────────
-- 📊 İndeksler (performans için)
-- ─────────────────────────────────────────
CREATE INDEX IF NOT EXISTS idx_emails_status     ON emails(status);
CREATE INDEX IF NOT EXISTS idx_emails_received   ON emails(received_at DESC);
CREATE INDEX IF NOT EXISTS idx_drafts_email_id   ON drafts(email_id);
