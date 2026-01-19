package app;

import java.sql.Connection; //koneksi ke database
import java.sql.DriverManager; //driver JDBC (PostgreSQL)
import java.sql.PreparedStatement; //menjalankan query SQL
import java.sql.SQLException; //menangani error yang berhubungan dengan database

public class DatabaseHelper { //semua proses database
    
    // BUAT KONFIGURASI DATABASE KE POSTGRESQL
    // 1. Pastikan nama database sesuai dengan yang ada di gambar kamu: "db_sweetbite"
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/db_sweetbite";
    
    // 2. Masukkan Username PostgreSQL kamu (Default biasanya "postgres")
    private static final String USER = "postgres"; 
    
    // 3. Ganti sesuai dengan password database PostgreSQL
    private static final String PASS = "adelia695"; 

    // Method untuk Cek Koneksi saat aplikasi mulai
    public static void initializeDB() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            System.out.println("✅ Berhasil konek ke Database PostgreSQL: db_sweetbite");
        } catch (SQLException e) {
            System.out.println("❌ Gagal konek ke Database. Cek URL, User, atau Password.");
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method untuk menyimpan data transaksi ke tabel 'pembelian'
    public static boolean simpanTransaksi(String nama, String jenis, String varian, int jumlah, double total) {
        // Query disesuaikan dengan kolom di gambar: nama_pembeli, jenis_cookies, varian_rasa, jumlah, total_bayar
        // (Kolom 'id' dan 'tanggal' tidak perlu ditulis karena akan terisi otomatis oleh database)
        String sql = "INSERT INTO pembelian(nama_pembeli, jenis_cookies, varian_rasa, jumlah, total_bayar) VALUES(?,?,?,?,?)";
        //? digunakan sebagai placeholder parameter
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nama); //parameter
            pstmt.setString(2, jenis);
            pstmt.setString(3, varian);
            pstmt.setInt(4, jumlah);
            pstmt.setDouble(5, total);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0; // baris yang tersimpan, maka transaksi berhasil
            
        } catch (SQLException e) {
            System.out.println("❌ Gagal menyimpan data transaksi: " + e.getMessage());
            return false;
        }
    }
}