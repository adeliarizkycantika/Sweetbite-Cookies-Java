package projek;

public class CookiesBase {
    protected String jenis;
    protected String varian;
    //protected → bisa diakses oleh class turunan (inheritance)
    
    public CookiesBase(String jenis, String varian) {
        this.jenis = jenis;
        this.varian = varian;
    }

    public void tampilInfo() {
        System.out.println("Jenis Cookies : " + jenis);
        System.out.println("Varian Rasa   : " + varian);
    }
}
