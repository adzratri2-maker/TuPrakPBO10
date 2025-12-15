package TuPrakPBO10;

public class Games4 extends Produk4{
    private int waktuMain;

    public Games4(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + judul +
               ", Penulis: " + penulis +
               ", Waktu Main: " + waktuMain + " jam";
    }
}
