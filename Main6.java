package TuPrakPBO10;

public class Main6 {
     public static void main(String[] args) {

        Produk komik = new Komik(
            "Jujutsu Kaisen", 
            "Gege Akutami", 
            236
        );

        Produk game = new Games(
            "Cyberpunk 2077", 
            "CD Projekt Red", 
            60
        );

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
