package TuPrakPBO10;

public class Main7 {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil("Avanza", "Darat");
        Kendaraan k2 = new Pesawat("Garuda", "Udara");
        Kendaraan k3 = new KapalLaut("Pelni", "Laut");

        k1.informasi();
        System.out.println();
        k2.informasi();
        System.out.println();
        k3.informasi();
    }
}
