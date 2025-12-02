# Infrafix - Laporan Warga untuk Infrastruktur

Proyek ini adalah aplikasi Java Spring Boot untuk mengelola laporan warga terkait aktivitas infrastruktur. Aplikasi ini menyediakan backend yang kuat untuk menangani laporan, penugasan, audit, penilaian, dan notifikasi.

## Dokumentasi API

Dokumentasi API terperinci akan dibuat dan dapat diakses [di sini](link-to-api-docs-if-available).

## Fitur Utama

*   **Manajemen Laporan:** Warga dapat mengajukan laporan mengenai masalah infrastruktur.
*   **Sistem Penugasan:** Laporan dapat ditugaskan kepada personel yang relevan untuk ditindaklanjuti.
*   **Jejak Audit:** Melacak perubahan dan tindakan terkait laporan.
*   **Sistem Penilaian:** Pengguna dapat menilai penyelesaian masalah yang dilaporkan.
*   **Notifikasi:** Memberi informasi kepada pengguna tentang status laporan mereka.

## Teknologi yang Digunakan

*   Java
*   Spring Boot
*   Maven
*   PostgreSQL (atau database lain)
*   JWT untuk otentikasi

## Memulai

### Prasyarat

*   Java Development Kit (JDK) 17 atau lebih tinggi
*   Maven 3.6.x atau lebih tinggi
*   Database PostgreSQL (atau database lain yang kompatibel)

### Pengaturan

1.  **Kloning repositori:**
    ```bash
    git clone git@github.com:sourchib/Infrafix_springboot.git
    cd Infrafix_springboot
    ```
2.  **Konfigurasi Database:**
    Perbarui `src/main/resources/application.properties` dengan detail koneksi database Anda.

    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/infrafix_db
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    spring.jpa.hibernate.ddl-auto=update
    ```
3.  **Build the project:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```

The application will start on `http://localhost:8080`.

## Struktur Proyek

Berikut adalah gambaran umum struktur direktori utama proyek:

```
.
├── src/
│   ├── main/
│   │   ├── java/id/infrafix/infrastruktur/
│   │   │   ├── auth/             # Kelas-kelas terkait otentikasi (controller, request)
│   │   │   ├── controller/       # Endpoint REST API untuk berbagai entitas
│   │   │   ├── core/             # Antarmuka dan layanan inti
│   │   │   ├── dto/              # Objek Transfer Data (DTO) untuk permintaan dan respons
│   │   │   ├── handler/          # Penanganan pengecualian global dan respons
│   │   │   ├── model/            # Entitas JPA (model database)
│   │   │   ├── repository/       # Antarmuka Spring Data JPA untuk akses database
│   │   │   ├── security/         # Konfigurasi keamanan (JWT, filter, dll.)
│   │   │   └── service/          # Logika bisnis dan layanan
│   │   └── resources/            # File konfigurasi (application.properties, jwt.properties)
│   └── test/                     # Kelas-kelas untuk pengujian unit dan integrasi
├── pom.xml                       # File konfigurasi proyek Maven
├── data.sql                      # Skrip SQL untuk inisialisasi data (opsional)
└── README.md                     # Dokumentasi proyek ini
```

## API Endpoints

(This section will be populated with specific API endpoints once the documentation is generated or extracted.)

*   `/api/auth` - User authentication
*   `/api/reports` - Manage citizen reports
*   `/api/assignments` - Manage report assignments
*   `/api/audits` - View audit trails
*   `/api/ratings` - Manage ratings
*   `/api/notifications` - Manage notifications
*   `/api/users` - User management
*   `/api/roles` - Role management
*   `/api/categories` - Report categories
*   `/api/status` - Report statuses
*   `/api/progress` - Report progress updates

### Autentikasi (JWT)

Aplikasi ini menggunakan JSON Web Tokens (JWT) untuk otentikasi. Berikut adalah langkah-langkah untuk mendaftar, masuk, dan menggunakan token JWT untuk mengakses endpoint yang dilindungi.

#### 1. Registrasi Pengguna Baru

Untuk mendaftar pengguna baru, kirim permintaan POST ke `/api/auth/register`.

**Contoh Permintaan (menggunakan Postman atau `curl`):**

```http
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
    "username": "newuser",
    "password": "password123",
    "email": "newuser@example.com"
}
```

**Contoh Respons Sukses:**

```json
{
    "status": "success",
    "message": "User registered successfully",
    "data": {
        "id": 1,
        "username": "newuser",
        "email": "newuser@example.com"
    }
}
```

#### 2. Login Pengguna dan Mendapatkan JWT

Setelah registrasi, Anda dapat login untuk mendapatkan token JWT dengan mengirim permintaan POST ke `/api/auth/login`.

**Contoh Permintaan (menggunakan Postman atau `curl`):**

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
    "username": "newuser",
    "password": "password123"
}
```

**Contoh Respons Sukses:**

```json
{
    "status": "success",
    "message": "Login successful",
    "data": {
        "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c"
    }
}
```

Simpan nilai `token` ini. Ini adalah JWT Anda yang akan digunakan untuk otentikasi permintaan selanjutnya.

#### 3. Menggunakan JWT untuk Mengakses Endpoint yang Dilindungi

Untuk mengakses endpoint yang memerlukan otentikasi, sertakan token JWT di header `Authorization` dengan skema `Bearer`.

**Contoh Permintaan (menggunakan Postman atau `curl`):**

```http
GET http://localhost:8080/api/reports
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```

Ganti `eyJhbGci...w5c` dengan token JWT aktual yang Anda terima saat login.

### Unggah Gambar untuk Laporan

Untuk membuat atau memperbarui laporan dengan gambar, Anda dapat menyertakan file gambar sebagai `MultipartFile` dengan nama `imageFile`.

**Contoh Permintaan (membuat laporan dengan gambar menggunakan Postman):**

```http
POST http://localhost:8080/api/reports
Content-Type: multipart/form-data

--boundary
Content-Disposition: form-data; name="reportRequest"
Content-Type: application/json

{
    "reportIdentifier": "REPORT-001",
    "statusId": 1,
    "reporterUserId": 1,
    "categoryId": 1,
    "officeId": "OFFICE-A",
    "note": "Jalan rusak di depan kantor."
}
--boundary
Content-Disposition: form-data; name="imageFile"; filename="report_image.jpg"
Content-Type: image/jpeg

[Binary content of report_image.jpg]
--boundary--
```

**Contoh Respons Sukses:**

```json
{
    "reportId": 1,
    "reportIdentifier": "REPORT-001",
    "statusId": 1,
    "reporterUserId": 1,
    "assignedByUserId": null,
    "assignedToUserId": null,
    "categoryId": 1,
    "officeId": "OFFICE-A",
    "note": "Jalan rusak di depan kantor.",
    "imageUrl": "/images/unique-image-name.jpg",
    "createdAt": "2023-10-27T10:00:00Z"
}
```

### Fitur Pagination

Endpoint `/api/reports` mendukung pagination untuk mengambil daftar laporan. Anda dapat menggunakan parameter query `page`, `size`, dan `sort`.

*   `page`: Nomor halaman yang ingin diambil (dimulai dari 0).
*   `size`: Jumlah item per halaman.
*   `sort`: Properti untuk mengurutkan data, diikuti dengan koma untuk arah pengurutan (misalnya, `createdAt,desc`).

**Contoh Permintaan (mengambil laporan dengan pagination):**

```http
GET http://localhost:8080/api/reports?page=0&size=10&sort=createdAt,desc
Authorization: Bearer [Your JWT Token]
```

**Contoh Respons Sukses:**

```json
{
    "content": [
        {
            "reportId": 1,
            "reportIdentifier": "REPORT-001",
            "statusId": 1,
            "reporterUserId": 1,
            "assignedByUserId": null,
            "assignedToUserId": null,
            "categoryId": 1,
            "officeId": "OFFICE-A",
            "note": "Jalan rusak di depan kantor.",
            "imageUrl": "/images/unique-image-name.jpg",
            "createdAt": "2023-10-27T10:00:00Z"
        },
        {
            "reportId": 2,
            "reportIdentifier": "REPORT-002",
            "statusId": 2,
            "reporterUserId": 1,
            "assignedByUserId": null,
            "assignedToUserId": null,
            "categoryId": 2,
            "officeId": "OFFICE-B",
            "note": "Lampu jalan mati.",
            "imageUrl": null,
            "createdAt": "2023-10-26T15:30:00Z"
        }
    ],
    "pageable": {
        "pageNumber": 0,
        "pageSize": 10,
        "sort": {
            "empty": false,
            "sorted": true,
            "unsorted": false
        },
        "offset": 0,
        "paged": true,
        "unpaged": false
    },
    "last": true,
    "totalPages": 1,
    "totalElements": 2,
    "size": 10,
    "number": 0,
    "sort": {
        "empty": false,
        "sorted": true,
        "unsorted": false
    },
    "first": true,
    "numberOfElements": 2,
    "empty": false
}
