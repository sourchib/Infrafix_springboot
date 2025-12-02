-----------------------------------------
-- INSERT ROLES
-----------------------------------------
INSERT INTO roles (role_id, role_name, description) VALUES
(1, 'citizen', 'Pengguna yang membuat dan memonitor laporan.'),
(2, 'admin', 'Pengguna dengan hak penuh untuk menugaskan dan mengelola sistem.'),
(3, 'technician', 'Pengguna yang bertugas menyelesaikan penugasan.')
ON CONFLICT (role_id) DO NOTHING;


-----------------------------------------
-- INSERT USERS admin password admin123 islam password user123 usman password user123
-----------------------------------------
INSERT INTO "public"."users" (id, role_id, username, email, password) VALUES
(1, 2, 'admin', 'lamine.admin@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2'),
(2, 2, 'isman', 'isman.super@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2'),
(3, 3, 'usman', 'usman.tech@infrafix.com', '$2y$10$vjfmlJwL1iQTn2C2NwpzFuR3LMRM7Pz9S800bDITPHSF/JB5hDpT2')
ON CONFLICT (id) DO NOTHING;


-----------------------------------------
-- INSERT STATUSES
-----------------------------------------
INSERT INTO statuses (status_id, status_name, description) VALUES
(1, 'open', 'Laporan baru dibuat'),
(2, 'in_progress', 'Sedang dikerjakan'),
(3, 'resolved', 'Selesai dikerjakan')
ON CONFLICT (status_id) DO NOTHING;


-----------------------------------------
-- INSERT CATEGORIES
-----------------------------------------
INSERT INTO categories (category_id, is_active, name, description, default_value) VALUES
(1, true, 'Listrik', 'Masalah terkait listrik', 'default'),
(2, true, 'Air', 'Masalah suplai air', 'default'),
(3, true, 'Kebersihan', 'Masalah kebersihan lingkungan', 'default')
ON CONFLICT (category_id) DO NOTHING;


-----------------------------------------
-- INSERT REPORTS
-----------------------------------------
INSERT INTO reports (
    report_id, report_identifier, category_id, status_id,
    reporter_user_id, assigned_to_user_id, assigned_by_user_id,
    office_id, note
) VALUES
(1, 'RPT001', 1, 1, 1, 3, 2, 'OFF001', 'Lampu jalan mati'),
(2, 'RPT002', 2, 2, 1, 3, 2, 'OFF002', 'Air tidak mengalir'),
(3, 'RPT003', 3, 3, 1, 3, 2, 'OFF003', 'Sampah menumpuk')
ON CONFLICT (report_id) DO NOTHING;


-----------------------------------------
-- INSERT ASSIGNMENTS
-----------------------------------------
INSERT INTO assignments (
    assignment_id, report_id, assigned_by_user_id, assigned_to_user_id,
    reporter_user_id, category_id, status_id, office_id, note
) VALUES
(1, 'RPT001', 2, 3, 1, 1, 1, 'OFF001', 'Segera dikerjakan'),
(2, 'RPT002', 2, 3, 1, 2, 2, 'OFF002', 'Butuh pengecekan'),
(3, 'RPT003', 2, 3, 1, 3, 3, 'OFF003', 'Sudah selesai')
ON CONFLICT (assignment_id) DO NOTHING;


-----------------------------------------
-- INSERT PROGRESS
-----------------------------------------
INSERT INTO progress (
    progress_id, assignment_id, actor_id, status_from_id, status_to_id,
    attachment_url, note
) VALUES
(1, 1, 3, 1, 2, NULL, 'Menuju lokasi'),
(2, 2, 3, 2, 3, NULL, 'Masalah diselesaikan'),
(3, 3, 3, 2, 3, NULL, 'Sudah dibersihkan')
ON CONFLICT (progress_id) DO NOTHING;


-----------------------------------------
-- INSERT NOTIFICATIONS
-----------------------------------------
INSERT INTO notifications (
    notification_id, user_id, assignment_id, is_read, title, body, channel
) VALUES
(1, 1, 1, false, 'Laporan diproses', 'Laporan Anda sedang ditangani', 'email'),
(2, 1, 2, true,  'Status diperbarui', 'Laporan telah selesai', 'sms'),
(3, 3, 3, false, 'Tugas baru', 'Ada tugas baru dari admin', 'push')
ON CONFLICT (notification_id) DO NOTHING;


-----------------------------------------
-- INSERT AUDITS
-----------------------------------------
INSERT INTO audits (
    audit_id, actor_id, entity_id, entity, action_type, old_values, new_values
) VALUES
(1, 2, 1, 'report', 'update', '{"status": "open"}', '{"status": "in_progress"}'),
(2, 2, 2, 'report', 'update', '{"status": "in_progress"}', '{"status": "resolved"}'),
(3, 3, 3, 'assignment', 'update', '{"note": null}', '{"note": "Sudah selesai"}')
ON CONFLICT (audit_id) DO NOTHING;


-----------------------------------------
-- INSERT RATINGS
-----------------------------------------
INSERT INTO ratings (rating_id, score, comment) VALUES
(1, 5, 'Sangat memuaskan'),
(2, 4, 'Baik dan cepat'),
(3, 3, 'Cukup baik')
ON CONFLICT (rating_id) DO NOTHING;
