import java.util.Scanner;

public class if_DiskonBaju {
    public static void main(String[] args) {
        Scanner = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = scanner.nextLine();
        System.out.print("Masukkan total belanja (Rp): ");
        double totalBelanja = scanner.nextDouble();
        double diskon = 0;
        if (totalBelanja >= 500000) {
            diskon = 0.20;
        } else if (totalBelanja >= 300000 && totalBelanja < 500000) {
            diskon = 0.10;
        }
        double totalDibayar = totalBelanja - (totalBelanja * diskon);
        System.out.println("\nHasil Perhitungan:");
        System.out.println("Nama Pelanggan: " + namaPelanggan);
        System.out.println("Total Belanja: Rp " + totalBelanja);
        System.out.println("Diskon: " + (diskon * 100) + "%");
        System.out.println("Total yang harus dibayar: Rp " + totalDibayar);
    }
}