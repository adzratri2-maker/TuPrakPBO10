package TuPrakPBO10;

public class Komik6 extends Produk6{
    private int jumlahHalaman;

    public Komik6(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + getJudul() +
               ", Penulis: " + getPenulis() +
               ", Jumlah Halaman: " + jumlahHalaman;
    }
}
