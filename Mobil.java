package TuPrakPBO10;

public class Mobil extends Kendaraan{
 String nama, jenis;

    public Mobil(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Mobil");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
