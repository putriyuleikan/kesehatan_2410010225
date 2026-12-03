package CRUD;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;

import java.sql.*;
import javax.swing.JOptionPane;

public class CRUD {

    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/kesehatan_2410010225";
    public Connection koneksidb;
    public String VAR_ID_PASIEN,VAR_ID_PEGAWAI,VAR_TANGGAL,VAR_NAMA,VAR_POLI,VAR_NAMA_DOKTER,VAR_NO_DOKTER,VAR_NO_APOTEKER,VAR_NO_KASIR,VAR_STATUS_PERIKSA,VAR_CHECKUP=null;
    public String VAR_TEMPAT_LAHIR,VAR_TANGGAL_LAHIR,VAR_PEKERJAAN,VAR_NO_HP,VAR_ALAMAT,VAR_GOLONGAN_DARAH,VAR_AGAMA,VAR_JENIS_KELAMIN,VAR_STATUS1=null;
    public String VAR_JAM,VAR_JAM1=null;
    public String VAR_USERNAME,VAR_PASSWORD,VAR_LEVEL=null;
    public String VAR_KTP,VAR_TANGGAL_DAFTAR=null;
    public String VAR_ID_OBAT,VAR_ID_RESEP=null;
    public String VAR_CATATAN=null;
    public String VAR_TOTAL,VAR_PEMBAYARAN,VAR_KEMBALI=null;
    public String VAR_TANGGAL_AWAL,VAR_TANGGAL_KADALUARSA,VAR_NAMA_OBAT,VAR_TAKARAN,VAR_STOK,VAR_KETERANGAN,VAR_HARGA=null;
    public String VAR_OBAT=null;
    public String VAR_KETERANGAN1,VAR_KETERANGAN2=null;
    public boolean DUPLIKASI=false;

    public CRUD() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public CRUD(String username, String password) {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_detail_pasien =====================
    public void simpanDetailPasien(String idPasien, String idPegawai, Date tanggal, String nama,
            String poli, String namaDokter, String noDokter, String noApoteker, String noKasir,
            String statusPeriksa, String checkup) {
        try {
            String sqlSimpan = "insert into t_detail_pasien (id_pasien, id_pegawai, tanggal, nama, poli, "
                    + "nama_dokter, no_dokter, no_apoteker, no_kasir, status_periksa, checkup) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_detail_pasien WHERE id_pasien = ? AND id_pegawai = ? AND tanggal = ? AND poli = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPasien);
            cekduplikasi.setString(2, idPegawai);
            cekduplikasi.setDate(3, tanggal);
            cekduplikasi.setString(4, poli);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_ID_PEGAWAI = data.getString("id_pegawai");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_POLI = data.getString("poli");
                this.VAR_NAMA_DOKTER = data.getString("nama_dokter");
                this.VAR_NO_DOKTER = data.getString("no_dokter");
                this.VAR_NO_APOTEKER = data.getString("no_apoteker");
                this.VAR_NO_KASIR = data.getString("no_kasir");
                this.VAR_STATUS_PERIKSA = data.getString("status_periksa");
                this.VAR_CHECKUP = data.getString("checkup");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idPasien);
                perintah.setString(2, idPegawai);
                perintah.setDate(3, tanggal);
                perintah.setString(4, nama);
                perintah.setString(5, poli);
                perintah.setString(6, namaDokter);
                perintah.setString(7, noDokter);
                perintah.setString(8, noApoteker);
                perintah.setString(9, noKasir);
                perintah.setString(10, statusPeriksa);
                perintah.setString(11, checkup);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveDetailPasien(String idPasien, String idPegawai, Date tanggal, String nama,
            String poli, String namaDokter, String noDokter, String noApoteker, String noKasir,
            String statusPeriksa, String checkup) {
        try {
            String sql = "INSERT INTO t_detail_pasien (id_pasien,id_pegawai,tanggal,nama,poli,nama_dokter,no_dokter,no_apoteker,no_kasir,status_periksa,checkup) value"
                    + "('" + idPasien + "', '" + idPegawai + "', '" + tanggal + "', '" + nama + "', '" + poli + "', '" + namaDokter + "', '" + noDokter + "', '" + noApoteker + "', '" + noKasir + "', '" + statusPeriksa + "', '" + checkup + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahDetailPasien(int idDetail, String idPasien, String idPegawai, Date tanggal, String nama,
            String poli, String namaDokter, String noDokter, String noApoteker, String noKasir,
            String statusPeriksa, String checkup) {
        try {
            String sqlUbah = "update t_detail_pasien set id_pasien=?, id_pegawai=?, tanggal=?, nama=?, poli=?, "
                    + "nama_dokter=?, no_dokter=?, no_apoteker=?, no_kasir=?, status_periksa=?, checkup=? "
                    + "where id_detail=?";

            String duplikasi = "SELECT * FROM t_detail_pasien WHERE id_detail = ? AND id_pasien = ? AND id_pegawai = ? "
                    + "AND tanggal = ? AND nama = ? AND poli = ? AND nama_dokter = ? AND no_dokter = ? "
                    + "AND no_apoteker = ? AND no_kasir = ? AND status_periksa = ? AND checkup = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idDetail);
            cekduplikasi.setString(2, idPasien);
            cekduplikasi.setString(3, idPegawai);
            cekduplikasi.setDate(4, tanggal);
            cekduplikasi.setString(5, nama);
            cekduplikasi.setString(6, poli);
            cekduplikasi.setString(7, namaDokter);
            cekduplikasi.setString(8, noDokter);
            cekduplikasi.setString(9, noApoteker);
            cekduplikasi.setString(10, noKasir);
            cekduplikasi.setString(11, statusPeriksa);
            cekduplikasi.setString(12, checkup);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_ID_PEGAWAI = data.getString("id_pegawai");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_POLI = data.getString("poli");
                this.VAR_NAMA_DOKTER = data.getString("nama_dokter");
                this.VAR_NO_DOKTER = data.getString("no_dokter");
                this.VAR_NO_APOTEKER = data.getString("no_apoteker");
                this.VAR_NO_KASIR = data.getString("no_kasir");
                this.VAR_STATUS_PERIKSA = data.getString("status_periksa");
                this.VAR_CHECKUP = data.getString("checkup");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, idPasien);
                perintah.setString(2, idPegawai);
                perintah.setDate(3, tanggal);
                perintah.setString(4, nama);
                perintah.setString(5, poli);
                perintah.setString(6, namaDokter);
                perintah.setString(7, noDokter);
                perintah.setString(8, noApoteker);
                perintah.setString(9, noKasir);
                perintah.setString(10, statusPeriksa);
                perintah.setString(11, checkup);
                perintah.setInt(12, idDetail);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusDetailPasien(int idDetail) {
        try {
            String sqlHapus = "delete from t_detail_pasien where id_detail = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idDetail);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_pegawai =====================
    public void simpanPegawai(String idPegawai, String nama, String tempatLahir, Date tanggalLahir,
            String pekerjaan, String noHp, String alamat, String golonganDarah, String agama,
            String jenisKelamin, String status1) {
        try {
            String sqlSimpan = "insert into t_pegawai (id_pegawai, nama, tempat_lahir, tanggal_lahir, pekerjaan, "
                    + "no_hp, alamat, golongan_darah, agama, jenis_kelamin, status1) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_pegawai WHERE id_pegawai = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPegawai);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_TEMPAT_LAHIR = data.getString("tempat_lahir");
                this.VAR_TANGGAL_LAHIR = data.getString("tanggal_lahir");
                this.VAR_PEKERJAAN = data.getString("pekerjaan");
                this.VAR_NO_HP = data.getString("no_hp");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_GOLONGAN_DARAH = data.getString("golongan_darah");
                this.VAR_AGAMA = data.getString("agama");
                this.VAR_JENIS_KELAMIN = data.getString("jenis_kelamin");
                this.VAR_STATUS1 = data.getString("status1");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idPegawai);
                perintah.setString(2, nama);
                perintah.setString(3, tempatLahir);
                perintah.setDate(4, tanggalLahir);
                perintah.setString(5, pekerjaan);
                perintah.setString(6, noHp);
                perintah.setString(7, alamat);
                perintah.setString(8, golonganDarah);
                perintah.setString(9, agama);
                perintah.setString(10, jenisKelamin);
                perintah.setString(11, status1);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePegawai(String idPegawai, String nama, String tempatLahir, Date tanggalLahir,
            String pekerjaan, String noHp, String alamat, String golonganDarah, String agama,
            String jenisKelamin, String status1) {
        try {
            String sql = "INSERT INTO t_pegawai (id_pegawai,nama,tempat_lahir,tanggal_lahir,pekerjaan,no_hp,alamat,golongan_darah,agama,jenis_kelamin,status1) value"
                    + "('" + idPegawai + "', '" + nama + "', '" + tempatLahir + "', '" + tanggalLahir + "', '" + pekerjaan + "', '" + noHp + "', '" + alamat + "', '" + golonganDarah + "', '" + agama + "', '" + jenisKelamin + "', '" + status1 + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPegawai(String idPegawai, String nama, String tempatLahir, Date tanggalLahir,
            String pekerjaan, String noHp, String alamat, String golonganDarah, String agama,
            String jenisKelamin, String status1) {
        try {
            String sqlUbah = "update t_pegawai set nama=?, tempat_lahir=?, tanggal_lahir=?, pekerjaan=?, "
                    + "no_hp=?, alamat=?, golongan_darah=?, agama=?, jenis_kelamin=?, status1=? "
                    + "where id_pegawai=?";

            String duplikasi = "SELECT * FROM t_pegawai WHERE id_pegawai = ? AND nama = ? AND tempat_lahir = ? "
                    + "AND tanggal_lahir = ? AND pekerjaan = ? AND no_hp = ? AND alamat = ? "
                    + "AND golongan_darah = ? AND agama = ? AND jenis_kelamin = ? AND status1 = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPegawai);
            cekduplikasi.setString(2, nama);
            cekduplikasi.setString(3, tempatLahir);
            cekduplikasi.setDate(4, tanggalLahir);
            cekduplikasi.setString(5, pekerjaan);
            cekduplikasi.setString(6, noHp);
            cekduplikasi.setString(7, alamat);
            cekduplikasi.setString(8, golonganDarah);
            cekduplikasi.setString(9, agama);
            cekduplikasi.setString(10, jenisKelamin);
            cekduplikasi.setString(11, status1);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_TEMPAT_LAHIR = data.getString("tempat_lahir");
                this.VAR_TANGGAL_LAHIR = data.getString("tanggal_lahir");
                this.VAR_PEKERJAAN = data.getString("pekerjaan");
                this.VAR_NO_HP = data.getString("no_hp");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_GOLONGAN_DARAH = data.getString("golongan_darah");
                this.VAR_AGAMA = data.getString("agama");
                this.VAR_JENIS_KELAMIN = data.getString("jenis_kelamin");
                this.VAR_STATUS1 = data.getString("status1");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, nama);
                perintah.setString(2, tempatLahir);
                perintah.setDate(3, tanggalLahir);
                perintah.setString(4, pekerjaan);
                perintah.setString(5, noHp);
                perintah.setString(6, alamat);
                perintah.setString(7, golonganDarah);
                perintah.setString(8, agama);
                perintah.setString(9, jenisKelamin);
                perintah.setString(10, status1);
                perintah.setString(11, idPegawai);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPegawai(String idPegawai) {
        try {
            String sqlHapus = "delete from t_pegawai where id_pegawai = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idPegawai);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_poli =====================
    public void simpanPoli(String idPoli, String nama, String poli, Time jam, Time jam1) {
        try {
            String sqlSimpan = "insert into t_poli (id_poli, nama, poli, jam, jam1) "
                    + "values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_poli WHERE id_poli = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPoli);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_POLI = data.getString("poli");
                this.VAR_JAM = data.getString("jam");
                this.VAR_JAM1 = data.getString("jam1");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idPoli);
                perintah.setString(2, nama);
                perintah.setString(3, poli);
                perintah.setTime(4, jam);
                perintah.setTime(5, jam1);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePoli(String idPoli, String nama, String poli, Time jam, Time jam1) {
        try {
            String sql = "INSERT INTO t_poli (id_poli,nama,poli,jam,jam1) value"
                    + "('" + idPoli + "', '" + nama + "', '" + poli + "', '" + jam + "', '" + jam1 + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPoli(String idPoli, String nama, String poli, Time jam, Time jam1) {
        try {
            String sqlUbah = "update t_poli set nama=?, poli=?, jam=?, jam1=? where id_poli=?";

            String duplikasi = "SELECT * FROM t_poli WHERE id_poli = ? AND nama = ? AND poli = ? AND jam = ? AND jam1 = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPoli);
            cekduplikasi.setString(2, nama);
            cekduplikasi.setString(3, poli);
            cekduplikasi.setTime(4, jam);
            cekduplikasi.setTime(5, jam1);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_POLI = data.getString("poli");
                this.VAR_JAM = data.getString("jam");
                this.VAR_JAM1 = data.getString("jam1");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, nama);
                perintah.setString(2, poli);
                perintah.setTime(3, jam);
                perintah.setTime(4, jam1);
                perintah.setString(5, idPoli);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPoli(String idPoli) {
        try {
            String sqlHapus = "delete from t_poli where id_poli = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idPoli);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_user =====================
    public void simpanUser(String nama, String username, String password, String level) {
        try {
            String sqlSimpan = "insert into t_user (nama, username, password, level) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM t_user WHERE username = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, username);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_USERNAME = data.getString("username");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_LEVEL = data.getString("level");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, nama);
                perintah.setString(2, username);
                perintah.setString(3, password);
                perintah.setString(4, level);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveUser(String nama, String username, String password, String level) {
        try {
            String sql = "INSERT INTO t_user (nama,username,password,level) value"
                    + "('" + nama + "', '" + username + "', '" + password + "', '" + level + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahUser(String username, String nama, String password, String level) {
        try {
            String sqlUbah = "update t_user set nama=?, password=?, level=? where username=?";

            String duplikasi = "SELECT * FROM t_user WHERE username = ? AND nama = ? AND password = ? AND level = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, username);
            cekduplikasi.setString(2, nama);
            cekduplikasi.setString(3, password);
            cekduplikasi.setString(4, level);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_NAMA = data.getString("nama");
                this.VAR_USERNAME = data.getString("username");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_LEVEL = data.getString("level");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, nama);
                perintah.setString(2, password);
                perintah.setString(3, level);
                perintah.setString(4, username);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusUser(String username) {
        try {
            String sqlHapus = "delete from t_user where username = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, username);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_pasien =====================
    public void simpanPasien(String idPasien, String ktp, String nama, String tempatLahir,
            Date tanggalLahir, String noHp, String alamat, String pekerjaan, String golonganDarah,
            String agama, String jenisKelamin, Date tanggalDaftar) {
        try {
            String sqlSimpan = "insert into t_pasien (id_pasien, ktp, nama, tempat_lahir, tanggal_lahir, no_hp, "
                    + "alamat, pekerjaan, golongan_darah, agama, jenis_kelamin, tanggal_daftar) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_pasien WHERE id_pasien = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPasien);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_KTP = data.getString("ktp");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_TEMPAT_LAHIR = data.getString("tempat_lahir");
                this.VAR_TANGGAL_LAHIR = data.getString("tanggal_lahir");
                this.VAR_NO_HP = data.getString("no_hp");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_PEKERJAAN = data.getString("pekerjaan");
                this.VAR_GOLONGAN_DARAH = data.getString("golongan_darah");
                this.VAR_AGAMA = data.getString("agama");
                this.VAR_JENIS_KELAMIN = data.getString("jenis_kelamin");
                this.VAR_TANGGAL_DAFTAR = data.getString("tanggal_daftar");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idPasien);
                perintah.setString(2, ktp);
                perintah.setString(3, nama);
                perintah.setString(4, tempatLahir);
                perintah.setDate(5, tanggalLahir);
                perintah.setString(6, noHp);
                perintah.setString(7, alamat);
                perintah.setString(8, pekerjaan);
                perintah.setString(9, golonganDarah);
                perintah.setString(10, agama);
                perintah.setString(11, jenisKelamin);
                perintah.setDate(12, tanggalDaftar);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePasien(String idPasien, String ktp, String nama, String tempatLahir,
            Date tanggalLahir, String noHp, String alamat, String pekerjaan, String golonganDarah,
            String agama, String jenisKelamin, Date tanggalDaftar) {
        try {
            String sql = "INSERT INTO t_pasien (id_pasien,ktp,nama,tempat_lahir,tanggal_lahir,no_hp,alamat,pekerjaan,golongan_darah,agama,jenis_kelamin,tanggal_daftar) value"
                    + "('" + idPasien + "', '" + ktp + "', '" + nama + "', '" + tempatLahir + "', '" + tanggalLahir + "', '" + noHp + "', '" + alamat + "', '" + pekerjaan + "', '" + golonganDarah + "', '" + agama + "', '" + jenisKelamin + "', '" + tanggalDaftar + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPasien(String idPasien, String ktp, String nama, String tempatLahir,
            Date tanggalLahir, String noHp, String alamat, String pekerjaan, String golonganDarah,
            String agama, String jenisKelamin, Date tanggalDaftar) {
        try {
            String sqlUbah = "update t_pasien set ktp=?, nama=?, tempat_lahir=?, tanggal_lahir=?, no_hp=?, "
                    + "alamat=?, pekerjaan=?, golongan_darah=?, agama=?, jenis_kelamin=?, tanggal_daftar=? "
                    + "where id_pasien=?";

            String duplikasi = "SELECT * FROM t_pasien WHERE id_pasien = ? AND ktp = ? AND nama = ? AND tempat_lahir = ? "
                    + "AND tanggal_lahir = ? AND no_hp = ? AND alamat = ? AND pekerjaan = ? "
                    + "AND golongan_darah = ? AND agama = ? AND jenis_kelamin = ? AND tanggal_daftar = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idPasien);
            cekduplikasi.setString(2, ktp);
            cekduplikasi.setString(3, nama);
            cekduplikasi.setString(4, tempatLahir);
            cekduplikasi.setDate(5, tanggalLahir);
            cekduplikasi.setString(6, noHp);
            cekduplikasi.setString(7, alamat);
            cekduplikasi.setString(8, pekerjaan);
            cekduplikasi.setString(9, golonganDarah);
            cekduplikasi.setString(10, agama);
            cekduplikasi.setString(11, jenisKelamin);
            cekduplikasi.setDate(12, tanggalDaftar);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_KTP = data.getString("ktp");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_TEMPAT_LAHIR = data.getString("tempat_lahir");
                this.VAR_TANGGAL_LAHIR = data.getString("tanggal_lahir");
                this.VAR_NO_HP = data.getString("no_hp");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_PEKERJAAN = data.getString("pekerjaan");
                this.VAR_GOLONGAN_DARAH = data.getString("golongan_darah");
                this.VAR_AGAMA = data.getString("agama");
                this.VAR_JENIS_KELAMIN = data.getString("jenis_kelamin");
                this.VAR_TANGGAL_DAFTAR = data.getString("tanggal_daftar");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, ktp);
                perintah.setString(2, nama);
                perintah.setString(3, tempatLahir);
                perintah.setDate(4, tanggalLahir);
                perintah.setString(5, noHp);
                perintah.setString(6, alamat);
                perintah.setString(7, pekerjaan);
                perintah.setString(8, golonganDarah);
                perintah.setString(9, agama);
                perintah.setString(10, jenisKelamin);
                perintah.setDate(11, tanggalDaftar);
                perintah.setString(12, idPasien);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPasien(String idPasien) {
        try {
            String sqlHapus = "delete from t_pasien where id_pasien = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idPasien);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_resep_dokter =====================
    public void simpanResepDokter(String idResep, String idPasien, String idObat, Date tanggal) {
        try {
            String sqlSimpan = "insert into t_resep_dokter (id_resep, id_pasien, id_obat, tanggal) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM t_resep_dokter WHERE id_resep = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_ID_OBAT = data.getString("id_obat");
                this.VAR_TANGGAL = data.getString("tanggal");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idResep);
                perintah.setString(2, idPasien);
                perintah.setString(3, idObat);
                perintah.setDate(4, tanggal);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveResepDokter(String idResep, String idPasien, String idObat, Date tanggal) {
        try {
            String sql = "INSERT INTO t_resep_dokter (id_resep,id_pasien,id_obat,tanggal) value"
                    + "('" + idResep + "', '" + idPasien + "', '" + idObat + "', '" + tanggal + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahResepDokter(String idResep, String idPasien, String idObat, Date tanggal) {
        try {
            String sqlUbah = "update t_resep_dokter set id_pasien=?, id_obat=?, tanggal=? where id_resep=?";

            String duplikasi = "SELECT * FROM t_resep_dokter WHERE id_resep = ? AND id_pasien = ? AND id_obat = ? AND tanggal = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            cekduplikasi.setString(2, idPasien);
            cekduplikasi.setString(3, idObat);
            cekduplikasi.setDate(4, tanggal);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_ID_OBAT = data.getString("id_obat");
                this.VAR_TANGGAL = data.getString("tanggal");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, idPasien);
                perintah.setString(2, idObat);
                perintah.setDate(3, tanggal);
                perintah.setString(4, idResep);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusResepDokter(String idResep) {
        try {
            String sqlHapus = "delete from t_resep_dokter where id_resep = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idResep);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_catatan =====================
    public void simpanCatatan(String idResep, String catatan) {
        try {
            String sqlSimpan = "insert into t_catatan (id_resep, catatan) "
                    + "values(?,?)";

            String duplikasi = "SELECT * FROM t_catatan WHERE id_resep = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_CATATAN = data.getString("catatan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idResep);
                perintah.setString(2, catatan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveCatatan(String idResep, String catatan) {
        try {
            String sql = "INSERT INTO t_catatan (id_resep,catatan) value"
                    + "('" + idResep + "', '" + catatan + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahCatatan(String idResep, String catatan) {
        try {
            String sqlUbah = "update t_catatan set catatan=? where id_resep=?";

            String duplikasi = "SELECT * FROM t_catatan WHERE id_resep = ? AND catatan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            cekduplikasi.setString(2, catatan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_CATATAN = data.getString("catatan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, catatan);
                perintah.setString(2, idResep);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusCatatan(String idResep) {
        try {
            String sqlHapus = "delete from t_catatan where id_resep = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idResep);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_detail_transaksi =====================
    public void simpanDetailTransaksi(String idResep, String idPasien, int total, int pembayaran, int kembali) {
        try {
            String sqlSimpan = "insert into t_detail_transaksi (id_resep, id_pasien, total, pembayaran, kembali) "
                    + "values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_detail_transaksi WHERE id_resep = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_TOTAL = data.getString("total");
                this.VAR_PEMBAYARAN = data.getString("pembayaran");
                this.VAR_KEMBALI = data.getString("kembali");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idResep);
                perintah.setString(2, idPasien);
                perintah.setInt(3, total);
                perintah.setInt(4, pembayaran);
                perintah.setInt(5, kembali);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveDetailTransaksi(String idResep, String idPasien, int total, int pembayaran, int kembali) {
        try {
            String sql = "INSERT INTO t_detail_transaksi (id_resep,id_pasien,total,pembayaran,kembali) value"
                    + "('" + idResep + "', '" + idPasien + "', '" + total + "', '" + pembayaran + "', '" + kembali + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahDetailTransaksi(String idResep, String idPasien, int total, int pembayaran, int kembali) {
        try {
            String sqlUbah = "update t_detail_transaksi set total=?, pembayaran=?, kembali=? "
                    + "where id_resep=? and id_pasien=?";

            String duplikasi = "SELECT * FROM t_detail_transaksi WHERE id_resep = ? AND id_pasien = ? "
                    + "AND total = ? AND pembayaran = ? AND kembali = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            cekduplikasi.setString(2, idPasien);
            cekduplikasi.setInt(3, total);
            cekduplikasi.setInt(4, pembayaran);
            cekduplikasi.setInt(5, kembali);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_TOTAL = data.getString("total");
                this.VAR_PEMBAYARAN = data.getString("pembayaran");
                this.VAR_KEMBALI = data.getString("kembali");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, total);
                perintah.setInt(2, pembayaran);
                perintah.setInt(3, kembali);
                perintah.setString(4, idResep);
                perintah.setString(5, idPasien);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusDetailTransaksi(String idResep, String idPasien) {
        try {
            String sqlHapus = "delete from t_detail_transaksi where id_resep = ? and id_pasien = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idResep);
            perintah.setString(2, idPasien);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_obat =====================
    public void simpanObat(String idObat, Date tanggalAwal, Date tanggalKadaluarsa, String namaObat,
            String takaran, int stok, String keterangan, int harga) {
        try {
            String sqlSimpan = "insert into t_obat (id_obat, tanggal_awal, tanggal_kadaluarsa, nama_obat, "
                    + "takaran, stok, keterangan, harga) "
                    + "values(?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_obat WHERE id_obat = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idObat);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_AWAL = data.getString("tanggal_awal");
                this.VAR_TANGGAL_KADALUARSA = data.getString("tanggal_kadaluarsa");
                this.VAR_NAMA_OBAT = data.getString("nama_obat");
                this.VAR_TAKARAN = data.getString("takaran");
                this.VAR_STOK = data.getString("stok");
                this.VAR_KETERANGAN = data.getString("keterangan");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idObat);
                perintah.setDate(2, tanggalAwal);
                perintah.setDate(3, tanggalKadaluarsa);
                perintah.setString(4, namaObat);
                perintah.setString(5, takaran);
                perintah.setInt(6, stok);
                perintah.setString(7, keterangan);
                perintah.setInt(8, harga);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveObat(String idObat, Date tanggalAwal, Date tanggalKadaluarsa, String namaObat,
            String takaran, int stok, String keterangan, int harga) {
        try {
            String sql = "INSERT INTO t_obat (id_obat,tanggal_awal,tanggal_kadaluarsa,nama_obat,takaran,stok,keterangan,harga) value"
                    + "('" + idObat + "', '" + tanggalAwal + "', '" + tanggalKadaluarsa + "', '" + namaObat + "', '" + takaran + "', '" + stok + "', '" + keterangan + "', '" + harga + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahObat(String idObat, Date tanggalAwal, Date tanggalKadaluarsa, String namaObat,
            String takaran, int stok, String keterangan, int harga) {
        try {
            String sqlUbah = "update t_obat set tanggal_awal=?, tanggal_kadaluarsa=?, nama_obat=?, "
                    + "takaran=?, stok=?, keterangan=?, harga=? where id_obat=?";

            String duplikasi = "SELECT * FROM t_obat WHERE id_obat = ? AND tanggal_awal = ? AND tanggal_kadaluarsa = ? "
                    + "AND nama_obat = ? AND takaran = ? AND stok = ? AND keterangan = ? AND harga = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idObat);
            cekduplikasi.setDate(2, tanggalAwal);
            cekduplikasi.setDate(3, tanggalKadaluarsa);
            cekduplikasi.setString(4, namaObat);
            cekduplikasi.setString(5, takaran);
            cekduplikasi.setInt(6, stok);
            cekduplikasi.setString(7, keterangan);
            cekduplikasi.setInt(8, harga);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_AWAL = data.getString("tanggal_awal");
                this.VAR_TANGGAL_KADALUARSA = data.getString("tanggal_kadaluarsa");
                this.VAR_NAMA_OBAT = data.getString("nama_obat");
                this.VAR_TAKARAN = data.getString("takaran");
                this.VAR_STOK = data.getString("stok");
                this.VAR_KETERANGAN = data.getString("keterangan");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setDate(1, tanggalAwal);
                perintah.setDate(2, tanggalKadaluarsa);
                perintah.setString(3, namaObat);
                perintah.setString(4, takaran);
                perintah.setInt(5, stok);
                perintah.setString(6, keterangan);
                perintah.setInt(7, harga);
                perintah.setString(8, idObat);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusObat(String idObat) {
        try {
            String sqlHapus = "delete from t_obat where id_obat = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idObat);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_transaksi =====================
    public void simpanTransaksi(String idResep, String idPasien, Date tanggal, String nama,
            String obat, int stok, int harga) {
        try {
            String sqlSimpan = "insert into t_transaksi (id_resep, id_pasien, tanggal, nama, obat, stok, harga) "
                    + "values(?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_transaksi WHERE id_resep = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_OBAT = data.getString("obat");
                this.VAR_STOK = data.getString("stok");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idResep);
                perintah.setString(2, idPasien);
                perintah.setDate(3, tanggal);
                perintah.setString(4, nama);
                perintah.setString(5, obat);
                perintah.setInt(6, stok);
                perintah.setInt(7, harga);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveTransaksi(String idResep, String idPasien, Date tanggal, String nama,
            String obat, int stok, int harga) {
        try {
            String sql = "INSERT INTO t_transaksi (id_resep,id_pasien,tanggal,nama,obat,stok,harga) value"
                    + "('" + idResep + "', '" + idPasien + "', '" + tanggal + "', '" + nama + "', '" + obat + "', '" + stok + "', '" + harga + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTransaksi(String idResep, String idPasien, Date tanggal, String nama,
            String obat, int stok, int harga) {
        try {
            String sqlUbah = "update t_transaksi set tanggal=?, nama=?, obat=?, stok=?, harga=? "
                    + "where id_resep=? and id_pasien=?";

            String duplikasi = "SELECT * FROM t_transaksi WHERE id_resep = ? AND id_pasien = ? AND tanggal = ? "
                    + "AND nama = ? AND obat = ? AND stok = ? AND harga = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idResep);
            cekduplikasi.setString(2, idPasien);
            cekduplikasi.setDate(3, tanggal);
            cekduplikasi.setString(4, nama);
            cekduplikasi.setString(5, obat);
            cekduplikasi.setInt(6, stok);
            cekduplikasi.setInt(7, harga);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_RESEP = data.getString("id_resep");
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_NAMA = data.getString("nama");
                this.VAR_OBAT = data.getString("obat");
                this.VAR_STOK = data.getString("stok");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setDate(1, tanggal);
                perintah.setString(2, nama);
                perintah.setString(3, obat);
                perintah.setInt(4, stok);
                perintah.setInt(5, harga);
                perintah.setString(6, idResep);
                perintah.setString(7, idPasien);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTransaksi(String idResep, String idPasien) {
        try {
            String sqlHapus = "delete from t_transaksi where id_resep = ? and id_pasien = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idResep);
            perintah.setString(2, idPasien);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_rekam_medis =====================
    public void simpanRekamMedis(String idRekam, String idPasien, String namaDokter, Date tanggal,
            String keterangan1, String keterangan2) {
        try {
            String sqlSimpan = "insert into t_rekam_medis (id_rekam, id_pasien, nama_dokter, tanggal, keterangan1, keterangan2) "
                    + "values(?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_rekam_medis WHERE id_rekam = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idRekam);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_NAMA_DOKTER = data.getString("nama_dokter");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_KETERANGAN1 = data.getString("keterangan1");
                this.VAR_KETERANGAN2 = data.getString("keterangan2");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idRekam);
                perintah.setString(2, idPasien);
                perintah.setString(3, namaDokter);
                perintah.setDate(4, tanggal);
                perintah.setString(5, keterangan1);
                perintah.setString(6, keterangan2);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveRekamMedis(String idRekam, String idPasien, String namaDokter, Date tanggal,
            String keterangan1, String keterangan2) {
        try {
            String sql = "INSERT INTO t_rekam_medis (id_rekam,id_pasien,nama_dokter,tanggal,keterangan1,keterangan2) value"
                    + "('" + idRekam + "', '" + idPasien + "', '" + namaDokter + "', '" + tanggal + "', '" + keterangan1 + "', '" + keterangan2 + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahRekamMedis(String idRekam, String idPasien, String namaDokter, Date tanggal,
            String keterangan1, String keterangan2) {
        try {
            String sqlUbah = "update t_rekam_medis set id_pasien=?, nama_dokter=?, tanggal=?, "
                    + "keterangan1=?, keterangan2=? where id_rekam=?";

            String duplikasi = "SELECT * FROM t_rekam_medis WHERE id_rekam = ? AND id_pasien = ? AND nama_dokter = ? "
                    + "AND tanggal = ? AND keterangan1 = ? AND keterangan2 = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idRekam);
            cekduplikasi.setString(2, idPasien);
            cekduplikasi.setString(3, namaDokter);
            cekduplikasi.setDate(4, tanggal);
            cekduplikasi.setString(5, keterangan1);
            cekduplikasi.setString(6, keterangan2);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PASIEN = data.getString("id_pasien");
                this.VAR_NAMA_DOKTER = data.getString("nama_dokter");
                this.VAR_TANGGAL = data.getString("tanggal");
                this.VAR_KETERANGAN1 = data.getString("keterangan1");
                this.VAR_KETERANGAN2 = data.getString("keterangan2");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, idPasien);
                perintah.setString(2, namaDokter);
                perintah.setDate(3, tanggal);
                perintah.setString(4, keterangan1);
                perintah.setString(5, keterangan2);
                perintah.setString(6, idRekam);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusRekamMedis(String idRekam) {
        try {
            String sqlHapus = "delete from t_rekam_medis where id_rekam = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idRekam);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== t_tambah_obat =====================
    public void simpanTambahObat(String idObat, String namaObat, int stok, String takaran,
            Date tanggalAwal, Date tanggalKadaluarsa, String keterangan, int harga) {
        try {
            String sqlSimpan = "insert into t_tambah_obat (id_obat, nama_obat, stok, takaran, tanggal_awal, "
                    + "tanggal_kadaluarsa, keterangan, harga) "
                    + "values(?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM t_tambah_obat WHERE id_obat = ? AND tanggal_awal = ? AND tanggal_kadaluarsa = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idObat);
            cekduplikasi.setDate(2, tanggalAwal);
            cekduplikasi.setDate(3, tanggalKadaluarsa);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_OBAT = data.getString("id_obat");
                this.VAR_NAMA_OBAT = data.getString("nama_obat");
                this.VAR_STOK = data.getString("stok");
                this.VAR_TAKARAN = data.getString("takaran");
                this.VAR_TANGGAL_AWAL = data.getString("tanggal_awal");
                this.VAR_TANGGAL_KADALUARSA = data.getString("tanggal_kadaluarsa");
                this.VAR_KETERANGAN = data.getString("keterangan");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idObat);
                perintah.setString(2, namaObat);
                perintah.setInt(3, stok);
                perintah.setString(4, takaran);
                perintah.setDate(5, tanggalAwal);
                perintah.setDate(6, tanggalKadaluarsa);
                perintah.setString(7, keterangan);
                perintah.setInt(8, harga);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveTambahObat(String idObat, String namaObat, int stok, String takaran,
            Date tanggalAwal, Date tanggalKadaluarsa, String keterangan, int harga) {
        try {
            String sql = "INSERT INTO t_tambah_obat (id_obat,nama_obat,stok,takaran,tanggal_awal,tanggal_kadaluarsa,keterangan,harga) value"
                    + "('" + idObat + "', '" + namaObat + "', '" + stok + "', '" + takaran + "', '" + tanggalAwal + "', '" + tanggalKadaluarsa + "', '" + keterangan + "', '" + harga + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTambahObat(int idObatDetail, String idObat, String namaObat, int stok, String takaran,
            Date tanggalAwal, Date tanggalKadaluarsa, String keterangan, int harga) {
        try {
            String sqlUbah = "update t_tambah_obat set id_obat = ?, nama_obat = ?, stok = ?, takaran = ?, "
                    + "tanggal_awal = ?, tanggal_kadaluarsa = ?, keterangan = ?, harga = ? "
                    + "where id_obat_detail = ?";

            String duplikasi = "SELECT * FROM t_tambah_obat WHERE id_obat_detail = ? AND id_obat = ? AND nama_obat = ? "
                    + "AND stok = ? AND takaran = ? AND tanggal_awal = ? AND tanggal_kadaluarsa = ? "
                    + "AND keterangan = ? AND harga = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idObatDetail);
            cekduplikasi.setString(2, idObat);
            cekduplikasi.setString(3, namaObat);
            cekduplikasi.setInt(4, stok);
            cekduplikasi.setString(5, takaran);
            cekduplikasi.setDate(6, tanggalAwal);
            cekduplikasi.setDate(7, tanggalKadaluarsa);
            cekduplikasi.setString(8, keterangan);
            cekduplikasi.setInt(9, harga);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_OBAT = data.getString("id_obat");
                this.VAR_NAMA_OBAT = data.getString("nama_obat");
                this.VAR_STOK = data.getString("stok");
                this.VAR_TAKARAN = data.getString("takaran");
                this.VAR_TANGGAL_AWAL = data.getString("tanggal_awal");
                this.VAR_TANGGAL_KADALUARSA = data.getString("tanggal_kadaluarsa");
                this.VAR_KETERANGAN = data.getString("keterangan");
                this.VAR_HARGA = data.getString("harga");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, idObat);
                perintah.setString(2, namaObat);
                perintah.setInt(3, stok);
                perintah.setString(4, takaran);
                perintah.setDate(5, tanggalAwal);
                perintah.setDate(6, tanggalKadaluarsa);
                perintah.setString(7, keterangan);
                perintah.setInt(8, harga);
                perintah.setInt(9, idObatDetail);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTambahObat(int idObatDetail) {
        try {
            String sqlHapus = "delete from t_tambah_obat where id_obat_detail = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idObatDetail);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}