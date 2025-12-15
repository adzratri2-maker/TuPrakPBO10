package TuPrakPBO10;

public class Main3 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto", 700);
        Games game = new Games("Resident Evil", "Capcom", 20);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
