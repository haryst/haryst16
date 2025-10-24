import java.util.Scanner;

public class BangunRuang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Pilih bangun ruang:");
        System.out.println("1. Balok");
        System.out.println("2. Kubus");
        System.out.println("3. Bola");
        System.out.print("Masukkan pilihan (1-3): ");
        int pilihan = scanner.nextInt();
        
        switch (pilihan) {
            case 1:
                // Balok
                System.out.print("Masukkan panjang: ");
                double panjang = scanner.nextDouble();
                System.out.print("Masukkan lebar: ");
                double lebar = scanner.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = scanner.nextDouble();
                
                double volumeBalok = panjang * lebar * tinggi;
                double luasPermukaanBalok = 2 * (panjang * lebar + panjang * tinggi + lebar * tinggi);
                
                System.out.println("Volume Balok: " + volumeBalok);
                System.out.println("Luas Permukaan Balok: " + luasPermukaanBalok);
                break;
                
            case 2:
                // Kubus
                System.out.print("Masukkan sisi: ");
                double sisi = scanner.nextDouble();
                
                double volumeKubus = sisi * sisi * sisi;
                double luasPermukaanKubus = 6 * sisi * sisi;
                
                System.out.println("Volume Kubus: " + volumeKubus);
                System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus);
                break;
                
            case 3:
                // Bola
                System.out.print("Masukkan jari-jari: ");
                double jariJari = scanner.nextDouble();
                
                double volumeBola = (4.0 / 3.0) * Math.PI * jariJari * jariJari * jariJari;
                double luasPermukaanBola = 4 * Math.PI * jariJari * jariJari;
                
                System.out.println("Volume Bola: " + volumeBola);
                System.out.println("Luas Permukaan Bola: " + luasPermukaanBola);
                break;
                
            default:
                System.out.println("Pilihan tidak valid.");
        }
        
        scanner.close();
    }
}
