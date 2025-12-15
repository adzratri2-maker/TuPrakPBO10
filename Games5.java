package TuPrakPBO10;

public class Games5 extends Produk5{
    private int waktuMain;

    public Games5(String judul, String penulis, int waktuMain) {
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
