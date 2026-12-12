# 🚗 GaraseKu Backend API

<p align="center">
  <img src="https://img.shields.io/badge/Java-26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 26" />
  <img src="https://img.shields.io/badge/Spring_Boot-4.1.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 4.1.1" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-316192?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Redis-Caching-DC382D?style=for-the-badge&logo=redis&logoColor=white" alt="Redis" />
  <img src="https://img.shields.io/badge/JWT-RSA_Asymmetric-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white" alt="JWT RSA" />
  <img src="https://img.shields.io/badge/Flyway-13.13.0-CC0200?style=for-the-badge&logo=flyway&logoColor=white" alt="Flyway" />
</p>

**GaraseKu** adalah layanan backend RESTful API modern yang dibangun menggunakan **Java 26** dan **Spring Boot 4.1.1**. Proyek ini dirancang dengan arsitektur berlapis (_layered architecture_) yang bersih untuk menangani autentikasi berbasis token asimetris (RSA JWT), manajemen pengguna (_user management_), pengaturan preferensi pengguna (_user settings_), serta kontrol akses berbasis peran (_Role-Based Access Control / RBAC_).

---

## ✨ Fitur Utama

- **🔐 Autentikasi & Otorisasi Aman (Stateless JWT):**
  - Menggunakan pasangan kunci asimetris **RSA (`pubkey.pem` & `privatekey.pem`)** dengan library `jjwt 0.13.0` untuk menandatangani dan memverifikasi _Access Token_ serta _Refresh Token_.
  - Hashing kata sandi menggunakan `BCryptPasswordEncoder`.
  - Pemisahan _token type_ (`access` vs `refresh`) untuk mencegah penyalahgunaan token.
- **🆔 Custom ULID Generator:**
  - Implementasi mandiri **Crockford Base32 ULID (26 karakter)** yang _thread-safe_ dan terurut secara kronologis (_lexicographically sortable_) sebagai _Primary Key_ entitas database.
- **🛡️ Role-Based Access Control (RBAC):**
  - Relasi _Many-to-Many_ antara pengguna (`master_users`) dan peran (`master_roles`), lengkap dengan pencarian _paginated_ dan _sorting_.
- **⚙️ Manajemen Preferensi Pengguna:**
  - Penyimpanan konfigurasi key-value per pengguna (`master_user_settings`) dengan batasan unik (`vuserid`, `vsettingkey`).
- **📋 Standardisasi Respons & Global Error Handling:**
  - Format respons API seragam menggunakan Java `record` (`ApiResponse` & `PaginationResponse`).
  - Penanganan pengecualian terpusat mengacu pada standar **RFC 7807 (`ProblemDetail`)** dengan zona waktu aplikasi `Asia/Jakarta` (WIB).
- **🗄️ Migrasi Database Terversi:**
  - Skema PostgreSQL dikelola secara otomatis menggunakan **Flyway** (`V1` hingga `V4`).

---

## 🛠️ Tech Stack

| Kategori               | Teknologi / Library                                              | Versi           |
| :--------------------- | :--------------------------------------------------------------- | :-------------- |
| **Bahasa Pemrograman** | Java (LTS/Modern Records & Pattern Matching)                     | `26`            |
| **Framework Utama**    | Spring Boot (`webmvc`, `security`, `data-jpa`, `validation`)     | `4.1.1`         |
| **Database & Pool**    | PostgreSQL & HikariCP                                            | Driver Runtime  |
| **In-Memory Store**    | Spring Data Redis                                                | Managed by Boot |
| **Database Migration** | Flyway (`flyway-core`, `flyway-database-postgresql`)             | `13.13.0`       |
| **Keamanan & Token**   | Spring Security & JJWT (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`) | `0.13.0`        |
| **Dokumentasi API**    | SpringDoc OpenAPI (Swagger UI)                                   | `3.1.0`         |
| **Build Tool**         | Apache Maven & Maven Wrapper                                     | `3.9.16`        |

---

## 📂 Struktur Proyek

```text
garaseku-website/
├── .mvn/wrapper/                  # Konfigurasi Maven Wrapper
├── src/
│   ├── main/
│   │   ├── java/com/faisalrmdhn/GaraseKu/
│   │   │   ├── config/            # Konfigurasi Spring Security (SecurityConfig)
│   │   │   ├── controller/        # REST Controllers (AuthController, RoleController)
│   │   │   ├── exception/         # Custom HTTP Exceptions (400, 401, 403, 404, dll.)
│   │   │   ├── handlers/          # Global Exception Handler (ProblemDetail RFC 7807)
│   │   │   ├── model/
│   │   │   │   ├── dto/           # Data Transfer Objects, Payloads & Responses (Java Records)
│   │   │   │   └── entity/        # Entitas JPA (MasterUser, MasterRole, MasterUserSetting)
│   │   │   ├── repository/        # Spring Data JPA Repositories dengan @EntityGraph
│   │   │   ├── security/          # JWT Filter & RSA Token Handler
│   │   │   ├── service/           # Business Logic Interfaces & Implementations
│   │   │   └── util/              # Custom ULID Generator & Anotasi @Ulid
│   │   └── resources/
│   │       ├── db/migrations/     # Skrip migrasi SQL Flyway (V1 - V4)
│   │       └── application.yaml   # Konfigurasi server, datasource, JPA, dan JWT
│   └── test/                      # Unit & Integration Tests (JUnit 5 & Mockito)
├── pom.xml                        # Dependensi dan plugin Maven
└── mvnw / mvnw.cmd                # Executable Maven Wrapper
```
