/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;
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
public class tbl_boat {
   private String namaDB = "pbo2_2310010300";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    public tbl_boat() {
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver(); 
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi tbl_boat berhasil!");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // CREATE
    public void SimpanBoat(String nama_boat, String pemilik_boat) {
        try {
            String sql = "INSERT INTO data_boat (nama_boat, pemilik_boat) VALUES (?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, nama_boat);
            perintah.setString(2, pemilik_boat);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data boat berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // READ
    public ResultSet TampilBoat() {
        ResultSet data = null;
        try {
            String sql = "SELECT * FROM data_boat";
            Statement perintah = koneksi.createStatement();
            data = perintah.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
        }
        return data;
    }

    // UPDATE
    public void UbahBoat(int id, String nama_boat, String pemilik_boat) {
        try {
            String sql = "UPDATE data_boat SET nama_boat = ?, pemilik_boat = ? WHERE id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, nama_boat);
            perintah.setString(2, pemilik_boat);
            perintah.setInt(3, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data boat berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    // DELETE
    public void HapusBoat(int id) {
        try {
            String sql = "DELETE FROM data_boat WHERE id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data boat berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }
    
    public ResultSet getDataBoat() {
    ResultSet rs = null;
    try {
        String sql = "SELECT id, nama_boat FROM data_boat"; // ✅ disesuaikan
        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data boat: " + e.getMessage());
    }
    return rs;
}
    
    public ResultSet getDataBoatById(int id) {
    ResultSet data = null;
    try {
        String sql = "SELECT * FROM data_boat WHERE id = ?";
        PreparedStatement perintah = koneksi.prepareStatement(sql);
        perintah.setInt(1, id);
        data = perintah.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data boat berdasarkan ID: " + e.getMessage());
    }
    return data;
}
    
    public void tampilDataBoat(JTable komponenTable, String SQL){
    try {
        Statement perintah = koneksi.createStatement();
        ResultSet data = perintah.executeQuery(SQL);
        ResultSetMetaData meta = data.getMetaData();
        int jumKolom = meta.getColumnCount();
        DefaultTableModel modelTable = new DefaultTableModel();
        
        // Header disesuaikan dengan kolom di data_boat: id, nama_boat, pemilik_boat
        modelTable.addColumn("ID Boat");      
        modelTable.addColumn("Nama Boat");    
        modelTable.addColumn("Pemilik Boat"); 
        
        modelTable.getDataVector().clear();
        modelTable.fireTableDataChanged();
        
        while(data.next()){
            Object[] row = new Object[jumKolom]; 
            
            // Loop disesuaikan untuk mengambil SEMUA kolom data (i <= jumKolom)
            for(int i = 1; i <= jumKolom; i++){
            row [i-1] = data.getObject(i);
            }
            modelTable.addRow(row);
        }
        komponenTable.setModel(modelTable);
    } catch (Exception e) {
        // Anda mungkin ingin menambahkan JOptionPane.showMessageDialog(null, "Error tampil data: " + e.getMessage()); di sini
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
