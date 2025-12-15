package TuPrakPBO10;

public class Produk4 {
    protected String judul;
    protected String penulis;

    public Produk4(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}
