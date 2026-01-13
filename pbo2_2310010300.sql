-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 13, 2026 at 03:47 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo2_2310010300`
--

-- --------------------------------------------------------

--
-- Table structure for table `data_boat`
--

CREATE TABLE `data_boat` (
  `id` int(11) NOT NULL,
  `nama_boat` varchar(50) NOT NULL,
  `pemilik_boat` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `data_boat`
--

INSERT INTO `data_boat` (`id`, `nama_boat`, `pemilik_boat`) VALUES
(1, 'Cahaya Pelita', 'Gusti Ihsan Abadi'),
(2, 'Jaya Abadi', 'Rahul Ilmi Ramadhan');

-- --------------------------------------------------------

--
-- Table structure for table `data_hasil_nelayan`
--

CREATE TABLE `data_hasil_nelayan` (
  `id` int(11) NOT NULL,
  `id_boat` int(11) NOT NULL,
  `jenis_ikan` varchar(50) NOT NULL,
  `banyak_ikan` int(11) NOT NULL,
  `tanggal_tangkap` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `data_hasil_nelayan`
--

INSERT INTO `data_hasil_nelayan` (`id`, `id_boat`, `jenis_ikan`, `banyak_ikan`, `tanggal_tangkap`) VALUES
(1, 1, 'Tuna', 450, '2025-11-03'),
(2, 2, 'Kakap', 500, '2025-06-15'),
(3, 1, 'Pari', 600, '2026-01-13');

-- --------------------------------------------------------

--
-- Table structure for table `data_lelang`
--

CREATE TABLE `data_lelang` (
  `id` int(11) NOT NULL,
  `id_hasil` int(11) NOT NULL,
  `tanggal_lelang` varchar(255) NOT NULL,
  `harga_perkg` int(12) NOT NULL,
  `total_penjualan` int(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `data_lelang`
--

INSERT INTO `data_lelang` (`id`, `id_hasil`, `tanggal_lelang`, `harga_perkg`, `total_penjualan`) VALUES
(1, 1, '2025-09-26', 60000, 27000000),
(2, 2, '2025-09-30', 70000, 35000000),
(4, 3, '2026-01-30', 75000, 45000000);

-- --------------------------------------------------------

--
-- Table structure for table `data_nelayan`
--

CREATE TABLE `data_nelayan` (
  `id` int(11) NOT NULL,
  `id_boat` int(11) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `alamat` varchar(100) NOT NULL,
  `no_hp` varchar(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `data_nelayan`
--

INSERT INTO `data_nelayan` (`id`, `id_boat`, `nama`, `alamat`, `no_hp`) VALUES
(1, 1, 'Mico Rustu Fareza', 'Jl. Handil Bakti', '08473236528'),
(2, 2, 'Ariya Saputra', 'Jl. Pramuka', '08981364532');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `data_boat`
--
ALTER TABLE `data_boat`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `data_hasil_nelayan`
--
ALTER TABLE `data_hasil_nelayan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_boat` (`id_boat`);

--
-- Indexes for table `data_lelang`
--
ALTER TABLE `data_lelang`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_hasil` (`id_hasil`);

--
-- Indexes for table `data_nelayan`
--
ALTER TABLE `data_nelayan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_boat` (`id_boat`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `data_boat`
--
ALTER TABLE `data_boat`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `data_hasil_nelayan`
--
ALTER TABLE `data_hasil_nelayan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `data_lelang`
--
ALTER TABLE `data_lelang`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `data_nelayan`
--
ALTER TABLE `data_nelayan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `data_hasil_nelayan`
--
ALTER TABLE `data_hasil_nelayan`
  ADD CONSTRAINT `data_hasil_nelayan_ibfk_1` FOREIGN KEY (`id_boat`) REFERENCES `data_boat` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `data_lelang`
--
ALTER TABLE `data_lelang`
  ADD CONSTRAINT `data_lelang_ibfk_1` FOREIGN KEY (`id_hasil`) REFERENCES `data_hasil_nelayan` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `data_nelayan`
--
ALTER TABLE `data_nelayan`
  ADD CONSTRAINT `data_nelayan_ibfk_1` FOREIGN KEY (`id_boat`) REFERENCES `data_boat` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
