import java.util.Scanner;

public class KalkulatorBangun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== KALKULATOR LUAS & VOLUME =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Luas Persegi Panjang");
            System.out.println("3. Luas Lingkaran");
            System.out.println("4. Luas Segitiga");
            System.out.println("5. Volume Kubus");
            System.out.println("6. Volume Balok");
            System.out.println("7. Volume Tabung");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi: ");
                    double sisi = input.nextDouble();
                    double luasPersegi = sisi * sisi;
                    System.out.println("Luas Persegi = " + luasPersegi);
                    break;

                case 2:
                    System.out.print("Masukkan panjang: ");
                    double panjang = input.nextDouble();
                    System.out.print("Masukkan lebar: ");
                    double lebar = input.nextDouble();
                    double luasPP = panjang * lebar;
                    System.out.println("Luas Persegi Panjang = " + luasPP);
                    break;

                case 3:
                    System.out.print("Masukkan jari-jari: ");
                    double r = input.nextDouble();
                    double luasLingkaran = Math.PI * r * r;
                    System.out.println("Luas Lingkaran = " + luasLingkaran);
                    break;

                case 4:
                    System.out.print("Masukkan alas: ");
                    double alas = input.nextDouble();
                    System.out.print("Masukkan tinggi: ");
                    double tinggi = input.nextDouble();
                    double luasSegitiga = 0.5 * alas * tinggi;
                    System.out.println("Luas Segitiga = " + luasSegitiga);
                    break;

                case 5:
                    System.out.print("Masukkan sisi: ");
                    double sisiKubus = input.nextDouble();
                    double volumeKubus = sisiKubus * sisiKubus * sisiKubus;
                    System.out.println("Volume Kubus = " + volumeKubus);
                    break;

                case 6:
                    System.out.print("Masukkan panjang: ");
                    double p = input.nextDouble();
                    System.out.print("Masukkan lebar: ");
                    double l = input.nextDouble();
                    System.out.print("Masukkan tinggi: ");
                    double t = input.nextDouble();
                    double volumeBalok = p * l * t;
                    System.out.println("Volume Balok = " + volumeBalok);
                    break;

                case 7:
                    System.out.print("Masukkan jari-jari: ");
                    double rt = input.nextDouble();
                    System.out.print("Masukkan tinggi: ");
                    double tt = input.nextDouble();
                    double volumeTabung = Math.PI * rt * rt * tt;
                    System.out.println("Volume Tabung = " + volumeTabung);
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);

        input.close();
    }
}