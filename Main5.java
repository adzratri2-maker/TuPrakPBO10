package TuPrakPBO10;

public class Main5 {
    public static void main(String[] args) {
    Komik komik = new Komik("Bleach", "Tite Kubo", 686);
    Games game = new Games("Software", "Nintendo", 50);

    komik.getJudul("Bleach: Thousand-Year Blood War");
    game.getPenulis("Bandai Namco");

    System.out.println(komik.getInfoProduk());
    System.out.println(game.getInfoProduk());
}
}
