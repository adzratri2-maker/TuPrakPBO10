package TuPrakPBO10;

public class KapalLaut extends Kendaraan{
    String nama, jenis;

    public KapalLaut(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Kapal Laut");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
