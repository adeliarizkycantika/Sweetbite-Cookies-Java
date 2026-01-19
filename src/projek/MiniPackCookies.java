package projek;

public class MiniPackCookies extends CookiesBase {

    public MiniPackCookies(String jenis, String varian) {
        super(jenis, varian);
    }

    //class turunan menggantikan method class induk.
    @Override //Polymorphism
    public void tampilInfo() {
        System.out.println("=== MINI COOKIES ===");
        System.out.println("Jenis Cookies : " + jenis);
        System.out.println("Varian Rasa   : " + varian);
    }
}
