/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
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
public class tbl_nelayan {
    private String databaseName = "pbo2_2310010300";
    private String url = "jdbc:mysql://localhost:3306/" + databaseName;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    public boolean validasi = false;
    public String VAR_NAMA = null;
    public String VAR_ALAMAT = null;
    public String VAR_NOHP = null;
    public int VAR_IDBOAT = 0;
    
    public tbl_nelayan() {
    try {
        Driver mysqldriver = new com.mysql.cj.jdbc.Driver(); // KOREKSI
        DriverManager.registerDriver(mysqldriver);
        koneksi = DriverManager.getConnection(url, username, password);
        System.out.println("Koneksi ke database berhasil!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal koneksi ke database: " + e.getMessage());
    }
}

    // CREATE (Simpan)
    public void SimpanNelayan(int id, int id_boat, String nama, String alamat, String no_hp) {
        try {
            String cek = "SELECT * FROM data_nelayan WHERE id = ?";
            PreparedStatement check = koneksi.prepareStatement(cek);
            check.setInt(1, id);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                validasi = true;
                VAR_NAMA = data.getString("nama");
                VAR_ALAMAT = data.getString("alamat");
                VAR_NOHP = data.getString("no_hp");
                VAR_IDBOAT = data.getInt("id_boat");
                JOptionPane.showMessageDialog(null, "ID Nelayan sudah terdaftar!");
            } else {
                validasi = false;
                String sql = "INSERT INTO data_nelayan (id, id_boat, nama, alamat, no_hp) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id);
                perintah.setInt(2, id_boat);
                perintah.setString(3, nama);
                perintah.setString(4, alamat);
                perintah.setString(5, no_hp);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // UPDATE (Ubah)
    public void ubahNelayan(int id, int id_boat, String nama, String alamat, String no_hp) {
        try {
            String sql = "UPDATE data_nelayan SET id_boat=?, nama=?, alamat=?, no_hp=? WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id_boat);
            perintah.setString(2, nama);
            perintah.setString(3, alamat);
            perintah.setString(4, no_hp);
            perintah.setInt(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    // DELETE (Hapus)
    public void hapusNelayan(int id) {
        try {
            String sql = "DELETE FROM data_nelayan WHERE id=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }
    
    public void tampilDataNelayan(JTable komponenTable, String SQL){
    try {
        Statement perintah = koneksi.createStatement();
        ResultSet data = perintah.executeQuery(SQL);
        ResultSetMetaData meta = data.getMetaData();
        int jumKolom = meta.getColumnCount(); // Akan bernilai 5 (id, nama_boat, nama, alamat, no_hp)
        
        DefaultTableModel modelTable = new DefaultTableModel();
        
        // Header JTable disesuaikan
        modelTable.addColumn("ID Nelayan");
        modelTable.addColumn("Nama Boat");    
        modelTable.addColumn("Nama");  
        modelTable.addColumn("Alamat");
        modelTable.addColumn("No HP");
        
        modelTable.getDataVector().clear();
        modelTable.fireTableDataChanged();
        
        while(data.next()){
            Object[] row = new Object[5]; // Sesuaikan dengan jumlah kolom tampil
            row[0] = data.getObject("id");
            row[1] = data.getObject("nama_boat"); // Harus berupa hasil JOIN dari query SQL
            row[2] = data.getObject("nama");
            row[3] = data.getObject("alamat");
            row[4] = data.getObject("no_hp");
            modelTable.addRow(row);
        }
        komponenTable.setModel(modelTable);
    } catch (Exception e) {
         System.err.println("Error tampil data nelayan: " + e.getMessage());
    }
}
    
    public ResultSet getDataBoatUntukCombo() {
    ResultSet rs = null;
    try {
        String sql = "SELECT id, nama_boat FROM data_boat";
        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal ambil data boat: " + e.getMessage());
    }
    return rs;
}
    
    public ResultSet getDataNelayanById(int id) {
    ResultSet data = null;
    try {
        String sql = "SELECT * FROM data_nelayan WHERE id = ?";
        PreparedStatement perintah = koneksi.prepareStatement(sql);
        perintah.setInt(1, id);
        data = perintah.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data nelayan berdasarkan ID: " + e.getMessage());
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
