package kesehatan_2410010225;

//CRUD
//import CRUD.CRUD;
//import javax.swing.JFrame;
//import javax.swing.JLabel;
//import javax.swing.JButton;
//import javax.swing.JPanel;
//import java.awt.GridBagLayout;
//import java.awt.GridBagConstraints;
//import java.awt.BorderLayout;
//import java.sql.Date;
//import java.sql.Time;

//JFrame
import frame.frameUtama;


public class kesehatan_2410010225 {
    
    public static void main(String[] args) {
        //TAMBAH
//      new CRUD().simpanPegawai("PG001", "Ani", "Makassar", Date.valueOf("1990-01-15"), "Dokter", "081234567890", "Jl. Melati", "O", "Islam", "Perempuan", "Aktif");
//      new CRUD().simpanPoli("POL001", "Poli Umum", "Umum", Time.valueOf("08:00:00"), Time.valueOf("14:00:00"));
//      new CRUD().simpanUser("Admin", "admin", "12345", "Administrator");
//      new CRUD().simpanPasien("P001", "1234567890123456", "Budi", "Makassar", Date.valueOf("2000-01-15"), "081234567890", "Jl. Melati", "Mahasiswa", "O", "Islam", "Laki-laki", Date.valueOf("2026-10-13"));
//      new CRUD().simpanObat("OB001", Date.valueOf("2026-01-01"), Date.valueOf("2027-01-01"), "Paracetamol", "500 mg", 100, "Obat tablet", 5000);
//      new CRUD().simpanResepDokter("R001", "P001", "OB001", Date.valueOf("2026-10-13"));
//      new CRUD().simpanDetailPasien("P001", "PG001", Date.valueOf("2026-10-13"), "Budi", "POL001", "Dr. Ani", "D001", "A001", "K001", "Selesai", "Umum");
//      new CRUD().simpanRekamMedis("RM001", "P001", "Dr. Ani", Date.valueOf("2026-10-13"), "Demam", "Diberi obat");
//      new CRUD().simpanTambahObat("OB001", "Paracetamol", 100, "500 mg", Date.valueOf("2026-01-01"), Date.valueOf("2027-01-01"), "Obat tablet", 5000);
//      new CRUD().simpanCatatan("R001", "Pasien perlu kontrol kembali.");
//      new CRUD().simpanDetailTransaksi("R001", "P001", 10000, 20000, 10000);
//      new CRUD().simpanTransaksi("R001", "P001", Date.valueOf("2026-10-13"), "Budi", "Paracetamol", 2, 5000);

//      HAPUS
//      new CRUD().hapusTransaksi("R001", "P001");
//      new CRUD().hapusDetailTransaksi("R001", "P001");
//      new CRUD().hapusCatatan("R001");
//      new CRUD().hapusTambahObat(1);
//      new CRUD().hapusRekamMedis("RM001");
//      new CRUD().hapusDetailPasien(1);
//      new CRUD().hapusResepDokter("R001");
//      new CRUD().hapusObat("OB001");
//      new CRUD().hapusPasien("P001");
//      new CRUD().hapusUser("admin");
//      new CRUD().hapusPoli("POL001");
//      new CRUD().hapusPegawai("PG001");

        new frameUtama().setVisible(true);
    }
}