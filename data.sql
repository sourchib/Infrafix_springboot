-- ====================================================================
-- LaporinYuk System DDL for PostgreSQL
-- FINAL CONSOLIDATED SCHEMA
-- ====================================================================

-- ------------------------------
-- 1. CORE MASTER DATA TABLES
-- ------------------------------

-- 1.1 UserRole Table (Definisi Peran: citizen, admin, technician)
CREATE TABLE UserRole (
    role_id SERIAL PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE NOT NULL, -- e.g., 'admin', 'technician', 'citizen'
    description TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 1.2 Status Table (Status yang Dapat Dikelola: Dalam Proses, Selesai, Ditolak, dll.)
CREATE TABLE Status (
    status_id SERIAL PRIMARY KEY,
    status_name VARCHAR(50) UNIQUE NOT NULL, -- e.g., 'DALAM PROSES', 'DITANGGAPI', 'SELESAI'
    display_color VARCHAR(10), -- Warna tampilan status (misalnya, '#28A745')
    is_initial BOOLEAN DEFAULT FALSE, -- Status default saat laporan dibuat
    is_final BOOLEAN DEFAULT FALSE, -- Status yang menandakan laporan ditutup
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 1.3 Category Table (Klasifikasi Laporan - Page 6)
CREATE TABLE Category (
    category_id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description TEXT,
    default_value VARCHAR(10),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);


-- ------------------------------
-- 2. USER AND ASSIGNMENT TABLES
-- ------------------------------

-- 2.1 User Table (Pengguna dan Admin - Page 1, 2)
CREATE TABLE "User" (
    user_id SERIAL PRIMARY KEY,
    role_id INTEGER REFERENCES UserRole(role_id) NOT NULL, -- FK: Menentukan peran pengguna
    
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone_number VARCHAR(20),
    office_id VARCHAR(10), -- ID Divisi/Kantor (Page 4)
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 2.2 Assignment Table (Laporan atau Penugasan Utama - Page 4)
CREATE TABLE Assignment (
    assignment_id SERIAL PRIMARY KEY,
    report_id VARCHAR(10) UNIQUE NOT NULL, -- ID Laporan Eksternal (L-001)
    
    status_id INTEGER REFERENCES Status(status_id) NOT NULL, -- FK: Status Laporan saat ini (Page 3)
    
    reporter_user_id INTEGER REFERENCES "User"(user_id), -- Pelapor (Role: citizen)
    assigned_by_user_id INTEGER REFERENCES "User"(user_id), -- Yang menugaskan (Role: admin)
    assigned_to_user_id INTEGER REFERENCES "User"(user_id), -- Yang ditugaskan (Role: technician)
    
    category_id INTEGER REFERENCES Category(category_id), 
    
    office_id VARCHAR(10), 
    note TEXT, -- Catatan penugasan (Page 4, 5)
    
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);


-- ------------------------------
-- 3. TRANSACTIONAL AND LOGGING TABLES
-- ------------------------------

-- 3.1 AssignmentProgress Table (Riwayat perubahan status - Page 12, 13)
CREATE TABLE Progress (
    progress_id SERIAL PRIMARY KEY,
    assignment_id INTEGER REFERENCES Assignment(assignment_id) NOT NULL,
    actor_id INTEGER REFERENCES "User"(user_id) NOT NULL, -- Pengguna yang melakukan perubahan
    
    status_from_id INTEGER REFERENCES Status(status_id), -- FK: Status sebelumnya
    status_to_id INTEGER REFERENCES Status(status_id) NOT NULL, -- FK: Status baru
    
    note TEXT, 
    attachment_url VARCHAR(255), 
    
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3.2 Rating Table (Penilaian dari Pelapor - Page 14, 15)
CREATE TABLE Rating (
    rating_id SERIAL PRIMARY KEY,
    assignment_id INTEGER UNIQUE REFERENCES Assignment(assignment_id) NOT NULL,
    reporter_user_id INTEGER REFERENCES "User"(user_id), -- Pengguna yang memberikan rating
    
    score INTEGER NOT NULL, 
    comment TEXT,
    
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3.3 Notification Table (Page 10, 11)
CREATE TABLE Notification (
    notification_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES "User"(user_id), 
    assignment_id INTEGER REFERENCES Assignment(assignment_id), 
    
    channel VARCHAR(50), 
    title VARCHAR(100),
    body TEXT,
    
    sent_at TIMESTAMP WITH TIME ZONE
);

-- 3.4 Audit Table (Mencatat semua aksi penting admin/sistem - Page 8, 9)
CREATE TABLE Audit (
    audit_id SERIAL PRIMARY KEY,
    entity VARCHAR(50) NOT NULL, 
    entity_id INTEGER NOT NULL, 
    actor_id INTEGER REFERENCES "User"(user_id), 
    
    action_type VARCHAR(20), 
    old_values JSONB, 
    new_values JSONB, 
    
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Initial Data for UserRole
INSERT INTO roles (role_id, role_name, description) VALUES
(1, 'citizen', 'Pengguna yang membuat dan memonitor laporan.'),
(2, 'admin', 'Pengguna dengan hak penuh untuk menugaskan dan mengelola sistem.'),
(3, 'technician', 'Pengguna yang bertugas menyelesaikan penugasan.');

INSERT INTO "public"."users" (id, role_id, username, email, password) VALUES
(1, 2, 'admin', 'lamine.admin@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2'),
(2, 2, 'islamn', 'hansi.super@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2'),
(3, 3, 'usman', 'usman.tech@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2')  -- Koma dihilangkan di sini
ON CONFLICT (id) DO NOTHING;