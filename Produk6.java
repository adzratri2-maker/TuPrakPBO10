package TuPrakPBO10;

public abstract class Produk6 {
    protected String judul;
    protected String penulis;

    public Produk6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // SETTER 
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // GETTER 
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }
    
    public abstract String getInfoProduk();
}
