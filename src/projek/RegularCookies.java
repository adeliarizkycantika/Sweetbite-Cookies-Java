package projek;

public class RegularCookies extends CookiesBase {

    public RegularCookies(String jenis, String varian) {
        super(jenis, varian);
    }

    @Override
    public void tampilInfo() {
        System.out.println("=== REGULAR COOKIES ===");
        System.out.println("Jenis Cookies : " + jenis);
        System.out.println("Varian Rasa   : " + varian);
    }
}
