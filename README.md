# Dizi / Film İzleme ve Değerlendirme Sistemi (NoSQL)

Spring Boot ve MongoDB ile geliştirilmiş web tabanlı dizi/film izleme, değerlendirme ve izleme listesi uygulaması.

## Teknolojiler

- Java 17
- Spring Boot 3.2
- Spring Data MongoDB
- Spring Security
- Thymeleaf
- Bootstrap

## Özellikler

- Kullanıcı kaydı ve girişi
- Film/dizi listeleme, filtreleme ve detay sayfaları
- Puanlama ve yorum
- Favoriler ve izleme listesi
- Diziler için sezon ve bölüm yönetimi
- Yönetici paneli (içerik, tür, kullanıcı, yorum)

## Gereksinimler

- JDK 17+
- Maven 3.8+
- MongoDB (yerel veya [MongoDB Atlas](https://www.mongodb.com/atlas))

## Kurulum

1. Projeyi klonlayın:

```bash
git clone https://github.com/MahirErol/Movie_Archive_NoSQL.git
cd Movie_Archive_NoSQL
```

2. Veritabanı bağlantısı — iki seçenek:

**Yerel MongoDB (varsayılan):**

```bash
# mongodb://localhost:27017/moviesystem
mvn spring-boot:run
```

**MongoDB Atlas veya özel URI:**

```bash
copy src\main\resources\application-local.properties.example src\main\resources\application-local.properties
```

`application-local.properties` içine Atlas URI'nizi yazın (bu dosya repoya dahil edilmez).

Alternatif: ortam değişkeni:

```bash
set MONGODB_URI=mongodb+srv://...
mvn spring-boot:run
```

3. Uygulamayı açın: [http://localhost:8080](http://localhost:8080)

## Proje yapısı

```
src/main/java/com/example/moviesystem/
├── controller/       # Web ve admin controller'lar
├── service/          # İş mantığı
├── repository/       # MongoDB repository'ler
├── entity/           # @Document modelleri
├── dto/              # Form ve API DTO'ları
└── security/         # Spring Security yapılandırması
```

## Lisans

Bu proje eğitim amaçlı geliştirilmiştir.
