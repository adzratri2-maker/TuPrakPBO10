package TuPrakPBO10;

public class Produk5 {
    protected String judul;
    protected String penulis;

    public Produk5(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // ===== SETTER =====
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // ===== GETTER =====
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}
