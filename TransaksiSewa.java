public class TransaksiSewa {
    private String namaPenyewa;
    private Kendaraan kendaraan;

    public TransaksiSewa(String namaPenyewa, Kendaraan kendaraan) {
        this.namaPenyewa = namaPenyewa;
        this.kendaraan = kendaraan;
    }

    public void infoSewa() {
        System.out.print("Penyewa: " + namaPenyewa + " -> ");
        kendaraan.tampilkanInfo();
    }
}