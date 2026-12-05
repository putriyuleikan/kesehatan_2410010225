-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Nov 17, 2026 at 04:16 AM
-- Server version: 5.7.39
-- PHP Version: 8.3.26


SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `kesehatan_2410010225`
--

-- --------------------------------------------------------

--
-- Table structure for table `t_catatan`
--

CREATE TABLE `t_catatan` (
  `id_resep` varchar(6) NOT NULL,
  `catatan` text
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_catatan`
--

INSERT INTO `t_catatan` (`id_resep`, `catatan`) VALUES
('R1', 'Adadehh');

-- --------------------------------------------------------

--
-- Table structure for table `t_detail_pasien`
--

CREATE TABLE `t_detail_pasien` (
  `id_detail` int(11) NOT NULL,
  `id_pasien` varchar(6) DEFAULT NULL,
  `id_pegawai` varchar(6) DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `poli` varchar(25) DEFAULT NULL,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `no_dokter` varchar(10) DEFAULT NULL,
  `no_apoteker` varchar(10) DEFAULT NULL,
  `no_kasir` varchar(10) DEFAULT NULL,
  `status_periksa` varchar(20) DEFAULT NULL,
  `checkup` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_detail_pasien`
--

INSERT INTO `t_detail_pasien` (`id_detail`, `id_pasien`, `id_pegawai`, `tanggal`, `nama`, `poli`, `nama_dokter`, `no_dokter`, `no_apoteker`, `no_kasir`, `status_periksa`, `checkup`) VALUES
(4, 'P1', 'P1', '2020-12-12', 'uuut', 'P1', 'awa', '123', '123', '123', 'Periksa', 'Besok');

-- --------------------------------------------------------

--
-- Table structure for table `t_detail_transaksi`
--

CREATE TABLE `t_detail_transaksi` (
  `id_resep` varchar(6) NOT NULL,
  `id_pasien` varchar(6) DEFAULT NULL,
  `total` int(11) DEFAULT NULL,
  `pembayaran` int(11) DEFAULT NULL,
  `kembali` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_detail_transaksi`
--

INSERT INTO `t_detail_transaksi` (`id_resep`, `id_pasien`, `total`, `pembayaran`, `kembali`) VALUES
('R1', 'P1', 1, 100, 100);

-- --------------------------------------------------------

--
-- Table structure for table `t_obat`
--

CREATE TABLE `t_obat` (
  `id_obat` varchar(6) NOT NULL,
  `tanggal_awal` date DEFAULT NULL,
  `tanggal_kadaluarsa` date DEFAULT NULL,
  `nama_obat` varchar(100) DEFAULT NULL,
  `takaran` varchar(50) DEFAULT NULL,
  `stok` int(11) DEFAULT NULL,
  `keterangan` text,
  `harga` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_obat`
--

INSERT INTO `t_obat` (`id_obat`, `tanggal_awal`, `tanggal_kadaluarsa`, `nama_obat`, `takaran`, `stok`, `keterangan`, `harga`) VALUES
('O1', '2026-11-12', '2026-11-12', 'Paramex', '2 kali sehari', 1, 'resep dokter', 2000000);

-- --------------------------------------------------------

--
-- Table structure for table `t_pasien`
--

CREATE TABLE `t_pasien` (
  `id_pasien` varchar(6) NOT NULL,
  `ktp` varchar(16) DEFAULT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `tempat_lahir` varchar(100) DEFAULT NULL,
  `tanggal_lahir` date DEFAULT NULL,
  `no_hp` varchar(15) DEFAULT NULL,
  `alamat` text,
  `pekerjaan` varchar(100) DEFAULT NULL,
  `golongan_darah` varchar(2) DEFAULT NULL,
  `agama` varchar(10) DEFAULT NULL,
  `jenis_kelamin` varchar(15) DEFAULT NULL,
  `tanggal_daftar` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_pasien`
--

INSERT INTO `t_pasien` (`id_pasien`, `ktp`, `nama`, `tempat_lahir`, `tanggal_lahir`, `no_hp`, `alamat`, `pekerjaan`, `golongan_darah`, `agama`, `jenis_kelamin`, `tanggal_daftar`) VALUES
('P1', '1234', 'uut', 'Bjm', '2022-12-02', '1234', 'Jalan', 'CIO', 'AB', 'Islam', 'cewe', '2026-12-12');

-- --------------------------------------------------------

--
-- Table structure for table `t_pegawai`
--

CREATE TABLE `t_pegawai` (
  `id_pegawai` varchar(6) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `tempat_lahir` varchar(100) DEFAULT NULL,
  `tanggal_lahir` date DEFAULT NULL,
  `pekerjaan` varchar(100) DEFAULT NULL,
  `no_hp` varchar(12) DEFAULT NULL,
  `alamat` text,
  `golongan_darah` varchar(2) DEFAULT NULL,
  `agama` varchar(10) DEFAULT NULL,
  `jenis_kelamin` varchar(10) DEFAULT NULL,
  `status1` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_pegawai`
--

INSERT INTO `t_pegawai` (`id_pegawai`, `nama`, `tempat_lahir`, `tanggal_lahir`, `pekerjaan`, `no_hp`, `alamat`, `golongan_darah`, `agama`, `jenis_kelamin`, `status1`) VALUES
('P1', 'awa', 'Bjm', '2026-11-11', 'Mahasiswa', '12345', 'Jl. Jalan', 'B', 'Islam', 'Cewe', 'Menikah');

-- --------------------------------------------------------

--
-- Table structure for table `t_poli`
--

CREATE TABLE `t_poli` (
  `id_poli` varchar(6) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `poli` varchar(25) DEFAULT NULL,
  `jam` time DEFAULT NULL,
  `jam1` time DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_poli`
--

INSERT INTO `t_poli` (`id_poli`, `nama`, `poli`, `jam`, `jam1`) VALUES
('P1', 'Merlee', 'Gigi', '08:00:00', '08:00:30');

-- --------------------------------------------------------

--
-- Table structure for table `t_rekam_medis`
--

CREATE TABLE `t_rekam_medis` (
  `id_rekam` varchar(6) NOT NULL,
  `id_pasien` varchar(6) DEFAULT NULL,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `keterangan1` text,
  `keterangan2` text
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_rekam_medis`
--

INSERT INTO `t_rekam_medis` (`id_rekam`, `id_pasien`, `nama_dokter`, `tanggal`, `keterangan1`, `keterangan2`) VALUES
('R1', 'P1', 'Merli', '2023-12-12', 'hidup', 'aman');

-- --------------------------------------------------------

--
-- Table structure for table `t_resep_dokter`
--

CREATE TABLE `t_resep_dokter` (
  `id_resep` varchar(6) NOT NULL,
  `id_pasien` varchar(6) DEFAULT NULL,
  `id_obat` varchar(6) DEFAULT NULL,
  `tanggal` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_resep_dokter`
--

INSERT INTO `t_resep_dokter` (`id_resep`, `id_pasien`, `id_obat`, `tanggal`) VALUES
('R1', 'P1', 'O1', '2020-12-12');

-- --------------------------------------------------------

--
-- Table structure for table `t_tambah_obat`
--

CREATE TABLE `t_tambah_obat` (
  `id_obat_detail` int(11) NOT NULL,
  `id_obat` varchar(6) DEFAULT NULL,
  `nama_obat` varchar(100) DEFAULT NULL,
  `stok` int(11) DEFAULT NULL,
  `takaran` varchar(50) DEFAULT NULL,
  `tanggal_awal` date DEFAULT NULL,
  `tanggal_kadaluarsa` date DEFAULT NULL,
  `keterangan` text,
  `harga` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_tambah_obat`
--

INSERT INTO `t_tambah_obat` (`id_obat_detail`, `id_obat`, `nama_obat`, `stok`, `takaran`, `tanggal_awal`, `tanggal_kadaluarsa`, `keterangan`, `harga`) VALUES
(1, 'O1', 'Paramex', 2, '2x', '2020-12-12', '2030-12-12', 'Ambil', 100000);

-- --------------------------------------------------------

--
-- Table structure for table `t_transaksi`
--

CREATE TABLE `t_transaksi` (
  `id_resep` varchar(6) NOT NULL,
  `id_pasien` varchar(6) DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `obat` varchar(100) DEFAULT NULL,
  `stok` int(11) DEFAULT NULL,
  `harga` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_transaksi`
--

INSERT INTO `t_transaksi` (`id_resep`, `id_pasien`, `tanggal`, `nama`, `obat`, `stok`, `harga`) VALUES
('R1', 'P1', '2020-12-12', 'merli', 'paramex', 2, 100000);

-- --------------------------------------------------------

--
-- Table structure for table `t_user`
--

CREATE TABLE `t_user` (
  `id_user` int(11) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `username` varchar(100) DEFAULT NULL,
  `password` varchar(100) DEFAULT NULL,
  `level` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `t_user`
--

INSERT INTO `t_user` (`id_user`, `nama`, `username`, `password`, `level`) VALUES
(1, 'Merli', 'Merliana', 'abanggun', '1');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `t_catatan`
--
ALTER TABLE `t_catatan`
  ADD PRIMARY KEY (`id_resep`);

--
-- Indexes for table `t_detail_pasien`
--
ALTER TABLE `t_detail_pasien`
  ADD PRIMARY KEY (`id_detail`),
  ADD KEY `fk_detail_pasien_pasien` (`id_pasien`),
  ADD KEY `fk_detail_pasien_pegawai` (`id_pegawai`),
  ADD KEY `fk_detail_pasien_poli` (`poli`);

--
-- Indexes for table `t_detail_transaksi`
--
ALTER TABLE `t_detail_transaksi`
  ADD PRIMARY KEY (`id_resep`),
  ADD KEY `fk_detail_transaksi_pasien` (`id_pasien`);

--
-- Indexes for table `t_obat`
--
ALTER TABLE `t_obat`
  ADD PRIMARY KEY (`id_obat`);

--
-- Indexes for table `t_pasien`
--
ALTER TABLE `t_pasien`
  ADD PRIMARY KEY (`id_pasien`);

--
-- Indexes for table `t_pegawai`
--
ALTER TABLE `t_pegawai`
  ADD PRIMARY KEY (`id_pegawai`);

--
-- Indexes for table `t_poli`
--
ALTER TABLE `t_poli`
  ADD PRIMARY KEY (`id_poli`);

--
-- Indexes for table `t_rekam_medis`
--
ALTER TABLE `t_rekam_medis`
  ADD PRIMARY KEY (`id_rekam`),
  ADD KEY `fk_rekam_medis_pasien` (`id_pasien`);

--
-- Indexes for table `t_resep_dokter`
--
ALTER TABLE `t_resep_dokter`
  ADD PRIMARY KEY (`id_resep`),
  ADD KEY `fk_resep_pasien` (`id_pasien`),
  ADD KEY `fk_resep_obat` (`id_obat`);

--
-- Indexes for table `t_tambah_obat`
--
ALTER TABLE `t_tambah_obat`
  ADD PRIMARY KEY (`id_obat_detail`),
  ADD KEY `fk_tambah_obat_obat` (`id_obat`);

--
-- Indexes for table `t_transaksi`
--
ALTER TABLE `t_transaksi`
  ADD PRIMARY KEY (`id_resep`),
  ADD KEY `fk_transaksi_pasien` (`id_pasien`);

--
-- Indexes for table `t_user`
--
ALTER TABLE `t_user`
  ADD PRIMARY KEY (`id_user`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `t_detail_pasien`
--
ALTER TABLE `t_detail_pasien`
  MODIFY `id_detail` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `t_tambah_obat`
--
ALTER TABLE `t_tambah_obat`
  MODIFY `id_obat_detail` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `t_user`
--
ALTER TABLE `t_user`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `t_catatan`
--
ALTER TABLE `t_catatan`
  ADD CONSTRAINT `fk_catatan_resep` FOREIGN KEY (`id_resep`) REFERENCES `t_resep_dokter` (`id_resep`);

--
-- Constraints for table `t_detail_pasien`
--
ALTER TABLE `t_detail_pasien`
  ADD CONSTRAINT `fk_detail_pasien_pasien` FOREIGN KEY (`id_pasien`) REFERENCES `t_pasien` (`id_pasien`),
  ADD CONSTRAINT `fk_detail_pasien_pegawai` FOREIGN KEY (`id_pegawai`) REFERENCES `t_pegawai` (`id_pegawai`),
  ADD CONSTRAINT `fk_detail_pasien_poli` FOREIGN KEY (`poli`) REFERENCES `t_poli` (`id_poli`);

--
-- Constraints for table `t_detail_transaksi`
--
ALTER TABLE `t_detail_transaksi`
  ADD CONSTRAINT `fk_detail_transaksi_pasien` FOREIGN KEY (`id_pasien`) REFERENCES `t_pasien` (`id_pasien`),
  ADD CONSTRAINT `fk_detail_transaksi_resep` FOREIGN KEY (`id_resep`) REFERENCES `t_resep_dokter` (`id_resep`);

--
-- Constraints for table `t_rekam_medis`
--
ALTER TABLE `t_rekam_medis`
  ADD CONSTRAINT `fk_rekam_medis_pasien` FOREIGN KEY (`id_pasien`) REFERENCES `t_pasien` (`id_pasien`);

--
-- Constraints for table `t_resep_dokter`
--
ALTER TABLE `t_resep_dokter`
  ADD CONSTRAINT `fk_resep_obat` FOREIGN KEY (`id_obat`) REFERENCES `t_obat` (`id_obat`),
  ADD CONSTRAINT `fk_resep_pasien` FOREIGN KEY (`id_pasien`) REFERENCES `t_pasien` (`id_pasien`);

--
-- Constraints for table `t_tambah_obat`
--
ALTER TABLE `t_tambah_obat`
  ADD CONSTRAINT `fk_tambah_obat_obat` FOREIGN KEY (`id_obat`) REFERENCES `t_obat` (`id_obat`);

--
-- Constraints for table `t_transaksi`
--
ALTER TABLE `t_transaksi`
  ADD CONSTRAINT `fk_transaksi_pasien` FOREIGN KEY (`id_pasien`) REFERENCES `t_pasien` (`id_pasien`),
  ADD CONSTRAINT `fk_transaksi_resep` FOREIGN KEY (`id_resep`) REFERENCES `t_resep_dokter` (`id_resep`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
