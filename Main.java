import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    static ArrayList<TransaksiSewa> daftarSewa = new ArrayList<>();

    public static void main(String[] args) {
        isiDataKendaraan();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== SISTEM MANAJEMEN RENTAL ===");
            System.out.println("1. Lihat Daftar Kendaraan");
            System.out.println("2. Sewa Kendaraan");
            System.out.println("3. Lihat Data Penyewa");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    tampilkanKendaraan();
                    break;
                case 2:
                    prosesSewa(scanner);
                    break;
                case 3:
                    tampilkanPenyewa();
                    break;
                case 4:
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    
    static void isiDataKendaraan() {
        daftarKendaraan.add(new Mobil("Toyota", "Avanza", 2021, 4));
        daftarKendaraan.add(new Mobil("Honda", "Civic", 2022, 4));
        daftarKendaraan.add(new Motor("Yamaha", "NMAX", 2020, 2));
        daftarKendaraan.add(new Sepeda("Polygon", "Xtrada", 2023, "Gunung (MTB)"));
        daftarKendaraan.add(new Sepeda("United", "Slender", 2022, "Balap (Roadbike)"));
    }

    
    static void tampilkanKendaraan() {
        System.out.println("\n--- Daftar Kendaraan Tersedia ---");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Tidak ada kendaraan tersedia.");
        } else {
            for (int i = 0; i < daftarKendaraan.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarKendaraan.get(i).tampilkanInfo(); 
            }
        }
    }


    static void prosesSewa(Scanner scanner) {
        tampilkanKendaraan();
        System.out.print("\nMasukkan nomor kendaraan yang ingin disewa: ");
        int index = scanner.nextInt();
        scanner.nextLine(); 

        if (index > 0 && index <= daftarKendaraan.size()) {
            System.out.print("Masukkan Nama Penyewa: ");
            String nama = scanner.nextLine();

            
            Kendaraan kendaraanDipilih = daftarKendaraan.get(index - 1);

            
            daftarSewa.add(new TransaksiSewa(nama, kendaraanDipilih));

            
            daftarKendaraan.remove(index - 1);

            System.out.println("Berhasil menyewa kendaraan!");
        } else {
            System.out.println("Nomor kendaraan tidak valid.");
        }
    }

    
    static void tampilkanPenyewa() {
        System.out.println("\n--- Daftar Penyewa Saat Ini ---");
        if (daftarSewa.isEmpty()) {
            System.out.println("Belum ada data penyewaan.");
        } else {
            for (TransaksiSewa sewa : daftarSewa) {
                sewa.infoSewa();
            }
        }
    }
}