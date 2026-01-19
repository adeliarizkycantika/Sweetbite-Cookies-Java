package app;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import projek.*;

import java.util.*;

public class SweetBiteController { //penghubung antara GUI (FXML) dan logika program
    //komponen GUINYA
    @FXML private TextField tfNama;
    @FXML private ComboBox<String> cbJenis;
    @FXML private ComboBox<String> cbVarian;
    @FXML private TextField tfJumlah;
    @FXML private TextField tfTotal;
    @FXML private TextField tfBayar;
    @FXML private TextArea output;

    // List data sementara
    static List<String> daftarPembeli = new ArrayList<>();
    static List<CookiesBase> daftarProduk = new ArrayList<>();
    static List<Double> daftarTotalBayar = new ArrayList<>();
    static Set<String> setVarianUnik = new HashSet<>();

    Pricing7 pricing = new Pricing7(); //encapsulation

    @FXML
    public void initialize() {
        output.setStyle("-fx-font-family: monospace;");

        //tampilan gui pertama kali muncul
        DatabaseHelper.initializeDB(); 

        pricing.setHargaPerCookies(10000);

        cbJenis.getItems().addAll(
                "Cookies",
                "Soft Butter Cookies",
                "Paket Cookies Mini"
        );

        cbJenis.valueProperty().addListener((obs, oldVal, newVal) -> {
            cbVarian.getItems().clear(); //Reset varian +jenis cookies berubah

            if (newVal == null) return;

            if (newVal.equals("Cookies")) {
                cbVarian.getItems().addAll(
                        "Classic Original",
                        "Original Chocolate Chip",
                        "Double Chocolate Chip",
                        "Matcha with Chocolate Chip",
                        "Red Velvet with Chocolate Chip"
                );
            } else {
                cbVarian.getItems().addAll(
                        "Classic Original",
                        "Original Chocolate Chip",
                        "Double Chocolate Chip"
                );
            }
        });

        tfJumlah.textProperty().addListener((obs, oldVal, newVal) -> {
            updateTotalHarga();
        }); //jumlah berubah harga berubah

        cbJenis.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotalHarga();
        }); //jenis berubah total diperbarui
    }

    //METHOD HITUNG TOTAL HARGA OTOMATIS
    private void updateTotalHarga() {
    try {
        if (cbJenis.getValue() == null || tfJumlah.getText().isEmpty()) {
            tfTotal.clear();
            return;
        }

        int jumlah = Integer.parseInt(tfJumlah.getText());

        pricing.setDiskonRate(
                jumlah * pricing.getHargaPerCookies() >= 70000 ? 0.1 : 0
        );

        double total = pricing.hitungTotal(jumlah);
        tfTotal.setText("Rp " + (long) total);

    } catch (NumberFormatException e) {
        tfTotal.clear(); //Jika input bukan angka, kosongkan total
    }
}

    //METHOD PROSES PEMBELIAN
    @FXML
    public void prosesPembelian() {
        try {
            String nama = tfNama.getText();
            String jenis = cbJenis.getValue();
            String varian = cbVarian.getValue();
            
            // input agar tidak kosong, tidak error
            if (nama.isEmpty() || jenis == null || varian == null || tfJumlah.getText().isEmpty() || tfBayar.getText().isEmpty()) {
                output.setText("Mohon lengkapi semua data!");
                return;
            }

            int jumlah = Integer.parseInt(tfJumlah.getText());
            double uangBayar = Double.parseDouble(tfBayar.getText());

            //POLYMORPHISM
            CookiesBase produk = jenis.equals("Paket Cookies Mini")
                    ? new MiniPackCookies(jenis, varian)
                    : new RegularCookies(jenis, varian);

            pricing.setDiskonRate(
                    jumlah * pricing.getHargaPerCookies() >= 70000 ? 0.1 : 0
            );

            double total = pricing.hitungTotal(jumlah);
            double kembalian = uangBayar - total;

            if (kembalian < 0) {
                output.setText("Uang tidak cukup!");
                return;
            }

            //SIMPAN KE DATABASE
            boolean isSaved = DatabaseHelper.simpanTransaksi(nama, jenis, varian, jumlah, total);
            String statusDb = isSaved ? "Data Tersimpan di Database ✅" : "Gagal Simpan Database ❌";
            // ----------------------------------------

            daftarPembeli.add(nama);
            daftarProduk.add(produk);
            daftarTotalBayar.add(total);
            setVarianUnik.add(varian);

            double hargaAwal = jumlah * pricing.getHargaPerCookies();
            double diskonPersen = pricing.getDiskonRate() * 100;

            output.setText(
                    "========== STRUK PEMBELIAN ==========\n" +
                    "           SweetBite Cookies 🍪\n" +
                    "Jl. Butter & Bliss No. 12, Kota Krunchy\n" +
                    "-----------------------------------------------------------\n" +
                    String.format("%-15s : %s\n", "Nama", nama) +
                    String.format("%-15s : %s\n", "Jenis", jenis) +
                    String.format("%-15s : %s\n", "Varian", varian) +
                    String.format("%-15s : %d pcs\n", "Jumlah", jumlah) +
                    String.format("%-15s : Rp %d\n", "Harga Awal", (long) hargaAwal) +
                    String.format("%-15s : %s\n", "Diskon",
                            diskonPersen > 0 ? (int) diskonPersen + "%" : "-") +
                    String.format("%-15s : Rp %d\n", "Total Bayar", (long) total) +
                    String.format("%-15s : Rp %.0f\n", "Bayar", uangBayar) +
                    String.format("%-15s : Rp %.0f\n", "Kembalian", kembalian) +

                    "------------------------------------------------------------\n" +
                    statusDb + "\n" +
                    "------------------------------------------------------------\n" +
                    "Terima kasih sudah belanja di SweetBite Cookies!\n" +
                    "Semoga harimu menyenangkan setelah makan sweetbite cookies."
                );

            } catch (NumberFormatException e) {
                output.setText("Input angka (Jumlah/Bayar) harus valid!");
            } catch (Exception e) {
                output.setText("Terjadi kesalahan: " + e.getMessage());
                e.printStackTrace();
            }
        }
}