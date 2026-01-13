/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.util.Set;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author ACER
 */
public class tbl_lelang {
    private String databaseName = "pbo2_2310010300";
    private String url = "jdbc:mysql://localhost:3306/" + databaseName;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    // Variabel untuk menampung data hasil SELECT
    // Kolom 'id' adalah AUTO_INCREMENT, jadi tidak perlu di set manual saat INSERT
    public int VAR_IDHASIL = 0;
    public String VAR_TANGGALLELANG = null; // Menggunakan String/VARCHAR sesuai permintaan
    public double VAR_HARGAPERKG = 0.0;
    public double VAR_TOTALPENJUALAN = 0.0;
    
    public tbl_lelang() {
    try {
        // Hapus Driver mysqldriver = new com.mysql.jdbc.Driver();
        // Hapus DriverManager.registerDriver(mysqldriver);
        koneksi = DriverManager.getConnection(url, username, password);
        System.out.println("Koneksi tbl_lelang berhasil!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal koneksi ke database: " + e.getMessage());
    }
}

    // CREATE (Simpan)
    // ID dihilangkan karena AUTO_INCREMENT. Kita cek ID Hasil agar tidak ada lelang ganda.
    public void SimpanLelang(int id_hasil, String tanggal_lelang, double harga_perkg, double total_penjualan) {
        try {
            // 1. Cek apakah ID Hasil Tangkapan sudah pernah dilelang
            String cek = "SELECT * FROM data_lelang WHERE id_hasil = ?";
            PreparedStatement check = koneksi.prepareStatement(cek);
            check.setInt(1, id_hasil);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID Hasil Tangkapan ini (" + id_hasil + ") sudah terdaftar di Lelang. Gunakan menu Ubah jika ada perubahan.");
            } else {
                // 2. Jika belum ada, lakukan INSERT
                String sql = "INSERT INTO data_lelang (id_hasil, tanggal_lelang, harga_perkg, total_penjualan) VALUES (?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_hasil);
                perintah.setString(2, tanggal_lelang);
                perintah.setDouble(3, harga_perkg);
                perintah.setDouble(4, total_penjualan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Lelang berhasil disimpan!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data Lelang: " + e.getMessage());
        }
    }

//    // READ (Untuk JTable)
//    public ResultSet getDataLelang() throws SQLException {
//        Statement st = koneksi.createStatement();
//        String sql = "SELECT * FROM data_lelang";
//        return st.executeQuery(sql);
//    }

    // UPDATE (Ubah)
    public void ubahLelang(int id_lelang, int id_hasil, String tanggal_lelang, double harga_perkg, double total_penjualan) {
        try {
            // Ubah berdasarkan ID Lelang (Primary Key)
            String sql = "UPDATE data_lelang SET id_hasil=?, tanggal_lelang=?, harga_perkg=?, total_penjualan=? WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id_hasil);
            perintah.setString(2, tanggal_lelang); // Disesuaikan menjadi String
            perintah.setDouble(3, harga_perkg);
            perintah.setDouble(4, total_penjualan);
            perintah.setInt(5, id_lelang); 
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Lelang berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data Lelang: " + e.getMessage());
        }
    }

    // DELETE (Hapus)
    public void hapusLelang(int id_lelang) {
        try {
            String sql = "DELETE FROM data_lelang WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id_lelang);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Lelang berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data Lelang: " + e.getMessage());
        }
    }
    
    // READ (Untuk mengambil semua data lelang)
    public ResultSet getDataLelang() {
    ResultSet rs = null;
    try {
        String sql = "SELECT * FROM data_lelang";
        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data lelang: " + e.getMessage());
    }
    return rs;
}
    
    // READ (Untuk JTable - Menggunakan JOIN)
    public void tampilDataLelang(JTable komponenTable, String SQL){
    try {
        Statement perintah = koneksi.createStatement();
        ResultSet data = perintah.executeQuery(SQL);
        
        DefaultTableModel modelTable = new DefaultTableModel();
        
        // Header: ID Lelang, ID Hasil Tangkapan, Jenis Ikan, Tgl Lelang, Harga/Kg, Total Penjualan
        modelTable.addColumn("ID Lelang");
        modelTable.addColumn("ID Hasil");
        modelTable.addColumn("Jenis Ikan"); // <--- Hasil JOIN
        modelTable.addColumn("Tgl Lelang");
        modelTable.addColumn("Harga/Kg");
        modelTable.addColumn("Total Penjualan");
        
        modelTable.getDataVector().clear();
        modelTable.fireTableDataChanged();
        
        while(data.next()){
            Object[] row = new Object[6]; // Jumlah kolom yang kita tampilkan
            row[0] = data.getObject("id");
            row[1] = data.getObject("id_hasil");
            row[2] = data.getObject("jenis_ikan"); // Hasil JOIN dari query SQL
            row[3] = data.getObject("tanggal_lelang");
            row[4] = data.getObject("harga_perkg");
            row[5] = data.getObject("total_penjualan");
            modelTable.addRow(row);
        }
        komponenTable.setModel(modelTable);
    } catch (Exception e) {
         System.err.println("Error tampil data lelang: " + e.getMessage());
    }
}
    
    // READ by ID (Untuk klik tabel)
    public ResultSet getDataLelangById(int idLelang) {
    try {
        String sql = "SELECT dl.id, dl.id_hasil, dt.jenis_ikan, dt.banyak_ikan, dl.tanggal_lelang, dl.harga_perkg, dl.total_penjualan "
                   + "FROM data_lelang dl "
                   + "JOIN data_tangkapan dt ON dl.id_hasil = dt.id "
                   + "WHERE dl.id = ?";
        PreparedStatement perintah = koneksi.prepareStatement(sql);
        perintah.setInt(1, idLelang);
        return perintah.executeQuery();
    } catch (SQLException e) {
        System.err.println("Error getDataLelangById: " + e.getMessage());
        return null;
    }
}

    public void cetakLaporan(String fileLaporan, String SQL){
        try {
            File file = new File(fileLaporan);
            JasperDesign jasDes = JRXmlLoader.load(file);
            JRDesignQuery query = new JRDesignQuery();
            query.setText(SQL);
            jasDes.setQuery(query);
            JasperReport jr = JasperCompileManager.compileReport(jasDes);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, this.koneksi);
            JasperViewer.viewReport(jp);
            
        } catch (Exception e) {
        }
    }

}
