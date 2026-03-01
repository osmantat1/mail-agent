---
version: 3.1.6
description: '[v3.1.6] embedded - Arduino/ESP32 Embedded Sistem Projesi. PlatformIO entegrasyonu.'
---

# ⚙️ Arduino/ESP32 Embedded Sistem Projesi

**Hedef:** Arduino, ESP32 veya diğer mikrodenetleyiciler için embedded sistem projeleri geliştirmek.

## 📂 Proje Klasör Yapısı

```
proje/
├── .gitignore
├── docs/ANALIZ/
├── src/
│   └── main.cpp            # Ana kod (veya .ino)
├── lib/                    # Kütüphaneler
├── include/                # Header dosyaları
├── platformio.ini          # PlatformIO yapılandırması
└── README.md
```

## 🔌 PlatformIO Kullanımı

**platformio.ini Örneği:**
```ini
[env:esp32dev]
platform = espressif32
board = esp32dev
framework = arduino
monitor_speed = 115200
```

---

*Bu workflow, embedded sistem geliştiricileri için tasarlanmıştır.*