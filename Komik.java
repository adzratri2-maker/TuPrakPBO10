package TuPrakPBO10;

public class Komik extends Produk{
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() +
               ", Jumlah Halaman: " + jumlahHalaman;
    }

    void setJudul(String bleach_ThousandYear_Blood_War) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void getJudul(String bleach_ThousandYear_Blood_War) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
