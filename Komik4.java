package TuPrakPBO10;

public class Komik4 extends Produk4{
    private int jumlahHalaman;

    public Komik4(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + judul +
               ", Penulis: " + penulis +
               ", Jumlah Halaman: " + jumlahHalaman;
    }
}
