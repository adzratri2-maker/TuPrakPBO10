package TuPrakPBO10;

public class Games6 extends Produk6{
    private int waktuMain;

    public Games6(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + getJudul() +
               ", Penulis: " + getPenulis() +
               ", Waktu Main: " + waktuMain + " jam";
    }
}
