---
version: 3.1.6
description: '[v3.1.6] coolify-deploy - Yeni bir projeyi Coolify (HAVSAN Cloud) üzerine deploy etme rehberi'
---

# 🚀 Coolify Deployment Rehberi

Bu iş akışı, GitHub üzerindeki bir **Private Repository**'nin Coolify sunucusuna güvenli bir şekilde deploy edilmesini sağlar.

## 1. Ön Hazırlık

1. [ ] GitHub'da `test` veya `production` branch'inin güncel olduğundan emin ol.
2. [ ] Projenin çalıştığı portu (örn: 3000) ve `Build Pack` (Nixpacks) türünü not et.

---

## 5. DNS ve Domain Ayarları

1. **Domain:** Projeye bir domain (örn: `api.musteri.com`) atayın.
2. **DNS:** Domain sağlayıcıda (Hostinger) ilgili A kaydının Coolify IP'sine yönlendiğini teyit et.

---

*Bu workflow, DevOps süreçleri için tasarlanmıştır.*