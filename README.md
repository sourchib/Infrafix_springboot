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
