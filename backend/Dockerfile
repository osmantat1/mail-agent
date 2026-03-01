# ─────────────────────────────────────────
# 📦 Mail Agent Backend — Dockerfile
#
# Çok aşamalı build (multi-stage):
# Aşama 1 (build)  → Maven ile JAR dosyası üretilir
# Aşama 2 (runtime) → Sadece JRE ile JAR çalıştırılır
# Böylece final image daha küçük olur (~200MB yerine ~500MB)
# ─────────────────────────────────────────

# ──── Aşama 1: Build ────
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Önce sadece pom.xml kopyala → bağımlılıkları önbelleğe al
# (bağımlılıklar değişmediğinde bu katman yeniden indirilmez)
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Kaynak kodları kopyala ve derle
COPY src ./src
RUN mvn package -DskipTests -q

# ──── Aşama 2: Runtime ────
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Build aşamasından üretilen JAR'ı kopyala
COPY --from=build /app/target/*.jar app.jar

# Uygulama 8080 portunda çalışacak
EXPOSE 8080

# Başlatma komutu
ENTRYPOINT ["java", "-jar", "app.jar"]
