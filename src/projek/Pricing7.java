package projek;

public class Pricing7 {
    private int hargaPerCookies;
    private double diskonRate;

    public Pricing7() {
        this.hargaPerCookies = 0;
        this.diskonRate = 0.0;
    }

    // SETTER
    public void setHargaPerCookies(int hargaPerCookies) {
        if (hargaPerCookies >= 0) {
            this.hargaPerCookies = hargaPerCookies;
        }
    }

    public void setDiskonRate(double diskonRate) {
        if (diskonRate >= 0 && diskonRate <= 1.0) {
            this.diskonRate = diskonRate;
        }
    }

    // GETTER
    public int getHargaPerCookies() {
        return hargaPerCookies;
    }

    public double getDiskonRate() {
        return diskonRate;
    }

    // HITUNG TOTAL
    public double hitungTotal(int jumlah) {
        int totalSebelum = jumlah * hargaPerCookies;
        double potongan = totalSebelum * diskonRate;
        return totalSebelum - potongan;
    }
}
