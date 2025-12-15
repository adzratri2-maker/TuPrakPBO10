package TuPrakPBO10;

public class Main4 {
 public static void main(String[] args) {
        Komik komik = new Komik("Attack on Titan", "Hajime Isayama", 139);
        Games game = new Games("God of War", "Santa Monica Studio", 25);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }   
}
