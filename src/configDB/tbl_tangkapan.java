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
import java.sql.Driver;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel; 
import java.sql.ResultSetMetaData;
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
public class tbl_tangkapan {
    private String databaseName = "pbo2_2310010300";
    private String url = "jdbc:mysql://localhost:3306/" + databaseName;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    // Variabel untuk menampung data hasil SELECT atau input
    public boolean validasi = false;
    public int VAR_IDBOAT = 0;
    public String VAR_JENISIKAN = null;
    public int VAR_BANYAKIKAN = 0;
    public String VAR_TANGGALTANGKAP = null;

    public tbl_tangkapan() {
    try {
        // Cukup panggil getConnection. Java/JDBC akan otomatis memuat driver com.mysql.cj.jdbc.Driver
        // asalkan library connector J sudah ada di project Anda.
        koneksi = DriverManager.getConnection(url, username, password);
        System.out.println("Koneksi ke database berhasil!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal koneksi ke database: " + e.getMessage());
    }
}

    // CREATE (Simpan)
    public void SimpanTangkapan(int id, int id_boat, String jenis_ikan, int banyak_ikan, String tanggal_tangkap) {
        try {
            // 1. Cek apakah ID sudah ada
            String cek = "SELECT * FROM data_hasil_nelayan WHERE id = ?";
            PreparedStatement check = koneksi.prepareStatement(cek);
            check.setInt(1, id);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                // Jika ID sudah ada, set variabel dan tampilkan pesan
                validasi = true;
                VAR_IDBOAT = data.getInt("id_boat");
                VAR_JENISIKAN = data.getString("jenis_ikan");
                VAR_BANYAKIKAN = data.getInt("banyak_ikan");
                VAR_TANGGALTANGKAP = data.getString("tanggal_tangkap");
                JOptionPane.showMessageDialog(null, "ID Tangkapan sudah terdaftar!");
            } else {
                // 2. Jika ID belum ada, lakukan INSERT
                validasi = false;
                String sql = "INSERT INTO data_hasil_nelayan (id, id_boat, jenis_ikan, banyak_ikan, tanggal_tangkap) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id);
                perintah.setInt(2, id_boat);
                perintah.setString(3, jenis_ikan);
                perintah.setInt(4, banyak_ikan);
                perintah.setString(5, tanggal_tangkap);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Tangkapan berhasil disimpan!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data Tangkapan: " + e.getMessage());
        }
    }

    // READ (Untuk JTable) - Metode ini diperlukan di Frame
//    public ResultSet getDataTangkapan() throws SQLException {
//        Statement st = koneksi.createStatement();
//        String sql = "SELECT * FROM data_hasil_nelayan";
//        return st.executeQuery(sql);
//    }
    
    // UPDATE (Ubah)
    public void ubahTangkapan(int id, int id_boat, String jenis_ikan, int banyak_ikan, String tanggal_tangkap) {
        try {
            String sql = "UPDATE data_hasil_nelayan SET id_boat=?, jenis_ikan=?, banyak_ikan=?, tanggal_tangkap=? WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id_boat);
            perintah.setString(2, jenis_ikan);
            perintah.setInt(3, banyak_ikan);
            perintah.setString(4, tanggal_tangkap);
            perintah.setInt(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Tangkapan berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data Tangkapan: " + e.getMessage());
        }
    }

    // DELETE (Hapus)
    public void hapusTangkapan(int id) {
        try {
            String sql = "DELETE FROM data_hasil_nelayan WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Tangkapan berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data Tangkapan: " + e.getMessage());
        }
    }
    
    public int getBanyakIkanById(int id_hasil) {
    try {
        // Query untuk mengambil kolom 'banyak_ikan' dari tabel 'data_hasil_nelayan'
        String sql = "SELECT banyak_ikan FROM data_hasil_nelayan WHERE id = ?";
        PreparedStatement perintah = koneksi.prepareStatement(sql);
        perintah.setInt(1, id_hasil);
        ResultSet rs = perintah.executeQuery();
        
        if (rs.next()) {
            // Jika data ditemukan, kembalikan nilai integer dari kolom banyak_ikan
            return rs.getInt("banyak_ikan");
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mendapatkan Banyak Ikan: " + e.getMessage());
    }
    // Kembalikan 0 jika gagal, error, atau ID Tangkapan tidak ditemukan
    return 0; 
}
    
//public ResultSet getDataTangkapan() {
//    ResultSet rs = null;
//    try {
//        String sql = "SELECT id, id_boat, jenis_ikan, banyak_ikan, tanggal_tangkap FROM data_hasil_nelayan"; // ✅ disesuaikan
//        Statement perintah = koneksi.createStatement();
//        rs = perintah.executeQuery(sql);
//    } catch (SQLException e) {
//        JOptionPane.showMessageDialog(null, "Gagal mengambil data hasil: " + e.getMessage());
//    }
//    return rs;
//}
    
    public ResultSet getDataTangkapan() {
    ResultSet rs = null;
    try {
        String sql = "SELECT * FROM data_hasil_nelayan"; // ✅ disesuaikan
        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data hasil: " + e.getMessage());
    }
    return rs;
}
    
    public void tampilDataTangkapan(JTable komponenTable, String SQL){
    try {
        Statement perintah = koneksi.createStatement();
        ResultSet data = perintah.executeQuery(SQL);
        
        DefaultTableModel modelTable = new DefaultTableModel();
        
        // Header: ID Tangkapan, Nama Boat, Jenis Ikan, Banyak Ikan, Tanggal Tangkap
        modelTable.addColumn("ID Tangkapan");
        modelTable.addColumn("Nama Boat");    // <--- Hasil JOIN
        modelTable.addColumn("Jenis Ikan");  
        modelTable.addColumn("Banyak Ikan");
        modelTable.addColumn("Tgl Tangkap");
        
        modelTable.getDataVector().clear();
        modelTable.fireTableDataChanged();
        
        while(data.next()){
            Object[] row = new Object[5]; // Jumlah kolom yang kita tampilkan
            row[0] = data.getObject("id");
            row[1] = data.getObject("nama_boat"); // Hasil JOIN dari query SQL
            row[2] = data.getObject("jenis_ikan");
            row[3] = data.getObject("banyak_ikan");
            row[4] = data.getObject("tanggal_tangkap");
            modelTable.addRow(row);
        }
        komponenTable.setModel(modelTable);
    } catch (Exception e) {
         System.err.println("Error tampil data tangkapan: " + e.getMessage());
    }
}
    
    // READ by ID (Untuk klik tabel)
    public ResultSet getDataTangkapanById(int id) {
    ResultSet data = null;
    try {
        String sql = "SELECT * FROM data_hasil_nelayan WHERE id = ?";
        PreparedStatement perintah = koneksi.prepareStatement(sql);
        perintah.setInt(1, id);
        data = perintah.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data tangkapan berdasarkan ID: " + e.getMessage());
    }
    return data;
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