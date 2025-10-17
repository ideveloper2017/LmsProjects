# Learning Management System (LMS) Backend

Bu loyiha Spring Boot + Kotlin bilan yozilgan Learning Management System backend API si hisoblanadi.

## Texnologiyalar

- **Framework**: Spring Boot 3.2.0
- **Til**: Kotlin 1.9.21
- **Baza**: PostgreSQL 15
- **Xavfsizlik**: Spring Security + JWT
- **Hujjatlar**: SpringDoc OpenAPI 3 (Swagger)
- **Mapping**: MapStruct
- **Test**: JUnit 5 + Mockito
- **Konteyner**: Docker + Docker Compose

## Arxitektura

Loyiha quyidagi qatlamlardan iborat:

```
Controller → Service → Repository → Entity
```

## Modullar

- **auth/** - Login, ro'yxatdan o'tish, JWT token boshqaruvi
- **users/** - Foydalanuvchi CRUD va rollar boshqaruvi
- **courses/** - Kurslar, bo'limlar va darslar
- **assignments/** - Topshiriqlar va testlar
- **submissions/** - Talabalar tomonidan yuborilgan topshiriqlar
- **grades/** - Baholash tizimi
- **notifications/** - Xabarlar tizimi
- **reports/** - Statistika va hisobotlar

## Rollar

- **ADMIN** - Tizim administratori
- **TUTOR** - Kurs yaratuvchi o'qituvchi
- **STUDENT** - Kursda o'qiydigan talaba
- **MANAGER** - Tizim kuzatuvchisi

## O'rnatish va Ishga Tushirish

### 1. Kerakli dasturlar

- Docker va Docker Compose
- Java 17+
- Gradle (agar lokal ishga tushirish kerak bo'lsa)

### 2. Loyihani klonlash

```bash
git clone <repository-url>
cd lms-backend
```

### 3. Docker bilan ishga tushirish

```bash
# Barcha servislar bilan ishga tushirish
docker-compose up -d

# Loglarni ko'rish
docker-compose logs -f app

# Servislarni to'xtatish
docker-compose down
```

### 4. Lokal ishga tushirish

```bash
# PostgreSQL ni ishga tushirish
docker-compose up postgres pgadmin -d

# Migratsiyalarni bajarish
./gradlew bootRun

# Yoki IDE dan ishga tushirish
```

## API Hujjatlari

Swagger UI: http://localhost:8080/swagger-ui.html

API docs: http://localhost:8080/v3/api-docs

## PostgreSQL ulanishi

- **Host**: localhost:5432
- **Database**: lms_db
- **Username**: lms_user
- **Password**: lms_password

## pgAdmin

- **URL**: http://localhost:5050
- **Email**: admin@lms.com
- **Password**: admin123

## Environment Variables

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/lms_db
    username: lms_user
    password: lms_password
  security:
    jwt:
      secret: your-secret-key
      expiration: 86400000
      refresh-expiration: 604800000
```

## Testlar

```bash
# Barcha testlarni ishga tushirish
./gradlew test

# Test coverage hisoboti
./gradlew test jacocoTestReport

# Integration testlar
./gradlew integrationTest
```

## Kod Sifati

- **Linting**: Ktlint
- **Code Coverage**: JaCoCo
- **Static Analysis**: Spring Boot Actuator

## Monitoring

Health check: http://localhost:8080/actuator/health

Metrics: http://localhost:8080/actuator/metrics

## Security

- JWT token asosidagi autentifikatsiya
- Role-based authorization (@PreAuthorize)
- Password encoding (BCrypt)
- CORS konfiguratsiyasi

## Database Schema

Loyiha quyidagi jadvallardan iborat:

- users - Foydalanuvchilar
- courses - Kurslar
- sections - Kurs bo'limlari
- lessons - Darslar
- assignments - Topshiriqlar
- submissions - Yuborilgan topshiriqlar
- grades - Baholar
- notifications - Xabarlar
- enrollments - Kursga yozilish

## Development

### Kod qo'shish

1. Yangi entity yaratish
2. Repository interface qo'shish
3. DTO va Mapper yaratish
4. Service class yaratish
5. Controller yaratish
6. Test fayllarini yozish

### Database o'zgarishlari

Liquibase changelog fayllarini `src/main/resources/db/changelog/` papkasiga qo'shing.

## Deployment

```bash
# Production build
./gradlew build -x test

# Docker image yaratish
docker build -t lms-backend .

# Konteyner ishga tushirish
docker run -p 8080:8080 lms-backend
```

## Troubleshooting

### Common Issues

1. **Port already in use**: `lsof -ti:8080 | xargs kill -9`
2. **Database connection**: Docker konteynerlar to'g'ri ishlayotganini tekshiring
3. **Memory issues**: XMS va XMX parametrlarini oshiring

### Logs

```bash
# Application logs
docker-compose logs -f app

# Database logs
docker-compose logs -f postgres
```

## Contributing

1. Fork qiling
2. Feature branch yaratish (`git checkout -b feature/amazing-feature`)
3. Commit qiling (`git commit -m 'Add amazing feature'`)
4. Push qiling (`git push origin feature/amazing-feature`)
5. Pull Request yarating

## License

Bu loyiha MIT License ostida tarqatiladi.

## Contact

Development team: dev@lms.com
