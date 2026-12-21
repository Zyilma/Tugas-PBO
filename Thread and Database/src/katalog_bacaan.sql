-- Database untuk Personal Hobby & Reading Catalog
-- Opsional: program Java sudah membuat ini otomatis. Pakai file ini kalau mau impor manual lewat phpMyAdmin.

CREATE DATABASE IF NOT EXISTS katalog_bacaan;
USE katalog_bacaan;

CREATE TABLE IF NOT EXISTS bacaan (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    judul     VARCHAR(150) NOT NULL,
    kategori  ENUM('Buku','Komik','Film') NOT NULL,
    status    ENUM('Sedang Dibaca','Selesai','Wishlist') NOT NULL,
    rating    DECIMAL(2,1) NOT NULL DEFAULT 0.0,
    progres   TINYINT UNSIGNED NOT NULL DEFAULT 0,
    CONSTRAINT chk_rating  CHECK (rating BETWEEN 0 AND 5),
    CONSTRAINT chk_progres CHECK (progres BETWEEN 0 AND 100)
);

INSERT INTO bacaan (judul, kategori, status, rating, progres) VALUES
('Laskar Pelangi',      'Buku',  'Selesai',       4.8, 100),
('Atomic Habits',       'Buku',  'Sedang Dibaca', 4.7, 60),
('One Piece Vol. 100',  'Komik', 'Sedang Dibaca', 4.9, 40),
('Your Name',           'Film',  'Selesai',       4.6, 100),
('Dilan 1990',          'Buku',  'Wishlist',      4.2, 0),
('Demon Slayer Vol. 1', 'Komik', 'Wishlist',      4.5, 0);
