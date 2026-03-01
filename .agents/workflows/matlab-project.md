---
version: 3.1.6
description: '[v3.1.6] matlab-project - MATLAB/Bilimsel Hesaplama Projesi. Antigravity + MATLAB entegrasyonu, eğitmen modu.'
---

# 📊 MATLAB/Bilimsel Hesaplama Projesi

**Matematikçiler, Mühendisler, Araştırmacılar**

Bu workflow, yazılım geliştirme deneyimi olmayan kullanıcılar için tasarlanmıştır. Her adım açıklanır, teknik terimler basitleştirilir.

---

## 📂 Proje Klasör Yapısı

```
proje/
├── .gitignore              # Git ignore kuralları
├── docs/ANALIZ/            # Analiz dosyaları
│   └── analiz_master.md
├── matlab/
│   ├── models/             # .m dosyaları (ana modeller)
│   ├── data/               # .mat, .csv, .xlsx dosyaları
│   ├── scripts/            # Yardımcı scriptler
│   └── tests/              # Test dosyaları
│   └── README.md           # MATLAB klasörü açıklaması
├── python/                 # (Opsiyonel) Python entegrasyonu
│   └── matlab_bridge.py    # MATLAB-Python köprüsü
└── README.md               # Proje açıklaması
```

---

## 🚀 Başlangıç Adımları

### 1. Proje Oluşturma

Antigravity'de yeni bir workspace açın:
1. File > Open Folder
2. Boş bir klasör seçin
3. Antigravity bu klasörü workspace olarak açacak

### 2. İlk Dosyalar

Şu dosyalar otomatik oluşturulacak:
- `.gitignore` – MATLAB geçici dosyalarını görmezden gelir
- `docs/ANALIZ/analiz_master.md` – Proje analizi
- `matlab/` klasörü – MATLAB kodlarınız burada

### 3. MATLAB + Antigravity Birlikte Çalışma

**Önemli:** İki IDE'yi birden açabilirsiniz!

1. **Antigravity'de:** `.m` dosyalarını düzenleyin
2. **MATLAB'da:** Aynı klasörü açın, değişiklikleri göreceksiniz
3. **Senkronizasyon:** Antigravity'de kaydettiğinizde, MATLAB otomatik yeniler

**Örnek İş Akışı:**
```
Antigravity'de: model.m dosyasını düzenle
↓
Kaydet (Ctrl+S)
↓
MATLAB'a geç
↓
>> run('model.m')  % Değişiklikleri test et
```

---

## 🎓 Eğitmen Modu (Matematikçiler İçin)

### Temel Kavramlar

**Git Nedir?**
Kodlarınızın "zaman makinesi"dir. Her değişikliği kaydeder, geri dönebilirsiniz.

**Antigravity Nedir?**
Yapay zeka destekli kod editörü. Sizin için kod yazabilir, hataları bulabilir.

**Workflow Nedir?**
İş akışı. Hangi adımları hangi sırayla yapacağınızı belirler.

### Takıldığınızda

> **💡 İpucu:** Yazılım konusunda takıldığınızda **Veysel**'e sorabilirsiniz. MATLAB/matematik konularında ise projenize devam edin, Antigravity size yardımcı olacak.

---

## 📝 Analiz Süreci

MATLAB projeleri için analiz süreci biraz farklıdır:

### Sorulacak Sorular

1. **Matematiksel Problem:** Hangi problemi çözüyorsunuz?
2. **Girdi Verileri:** Hangi verilerle çalışacaksınız? (.mat, .csv, .xlsx)
3. **Çıktı Formatı:** Sonuçlar nasıl görünmeli? (Grafik, tablo, rapor)
4. **Performans:** Büyük veri setleri var mı? Hız önemli mi?
5. **Entegrasyon:** Python veya başka araçlarla entegrasyon gerekli mi?

---

## ⚙️ Teknik Detaylar

### Git Ignore Kuralları

`.gitignore` dosyasında şunlar olmalı:
```
# MATLAB geçici dosyaları
*.asv
*.autosave
slprj/
*.slxc

# Veri dosyaları (çok büyükse)
data/*.mat
data/*.csv

# Python
__pycache__/
*.pyc
```

### MATLAB-Python Entegrasyonu (Opsiyonel)

Eğer Python kullanmak isterseniz:

```python
# python/matlab_bridge.py
import matlab.engine

# MATLAB engine başlat
eng = matlab.engine.start_matlab()

# MATLAB fonksiyonu çağır
result = eng.my_function(arg1, arg2)
```

---

## ✅ Kontrol Listesi

Her MATLAB projesi için:

- [ ] `docs/ANALIZ/analiz_master.md` dolduruldu
- [ ] `matlab/models/` klasöründe ana model dosyaları var
- [ ] `matlab/data/` klasöründe test verileri var
- [ ] `.gitignore` dosyası MATLAB dosyalarını kapsıyor
- [ ] README.md dosyası projeyi açıklıyor
- [ ] Git commit düzenli yapılıyor

---

## 🛠️ Sık Karşılaşılan Sorunlar

### "Antigravity'de değişiklik yaptım ama MATLAB görmüyor"

**Çözüm:** Antigravity'de kaydetmeyi unutmuş olabilirsiniz. `Ctrl+S` ile kaydedin.

### "Git ne işe yarıyor, kullanmak zorunda mıyım?"

**Cevap:** Evet! Git, kodlarınızı yedekler. Bilgisayarınız bozulsa bile kodlarınız GitHub'da güvende.

### "MATLAB lisansım yok, ne yapabilirim?"

**Alternatif:** Octave (MATLAB'ın ücretsiz alternatifi) kullanabilirsiniz. Antigravity ile aynı şekilde çalışır.

---

## 📚 Kaynaklar

- [MATLAB Dokümantasyonu](https://www.mathworks.com/help/matlab/)
- [Git Başlangıç Rehberi](https://git-scm.com/book/tr/v2)
- **Veysel'e Sor:** Yazılım konularında yardım için

---

*Bu workflow, matematikçiler ve mühendisler için özel olarak tasarlanmıştır.*