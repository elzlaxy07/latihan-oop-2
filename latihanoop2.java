import java.util.Scanner;

public class latihanoop2 {
    private static int saldo;
    private static final int BIAYA_TAP_IN = 3000;
    private static final int SALDO_MINIMUM_TAP_IN = 10000;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try (scanner) {
            System.out.print("Masukkan saldo awal kartu: Rp");
            saldo = scanner.nextInt();
            boolean running = true;
            while (running) {
                System.out.println("\n--- Sistem Kartu Kereta ---");
                System.out.println("Saldo Anda saat ini: Rp" + saldo);
                System.out.println("1. Tap In");
                System.out.println("2. Isi Ulang Saldo");
                System.out.println("3. Keluar");
                System.out.print("Pilih opsi: ");
                int pilihan = scanner.nextInt();
                
                switch (pilihan) {
                    case 1 -> tapIn();
                    case 2 -> isiUlang();
                    case 3 -> {
                        running = false;
                        System.out.println("Terima kasih telah menggunakan layanan kami.");
                    }
                    default -> System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                }
            }
        }
    }

    private static void tapIn() {
        if (saldo >= SALDO_MINIMUM_TAP_IN) {
            saldo -= BIAYA_TAP_IN;
            System.out.println("Tap In berhasil. Saldo Anda sekarang: Rp" + saldo);
        } else {
            System.out.println("Tap In gagal. Saldo tidak mencukupi. Silakan isi ulang saldo Anda.");
        }
    }

    private static void isiUlang() {
        System.out.print("Masukkan nominal isi ulang: Rp");
        int nominal = scanner.nextInt();
        if (nominal > 0) {
            saldo += nominal;
            System.out.println("Isi ulang berhasil. Saldo Anda sekarang: Rp" + saldo);
        } else {
            System.out.println("Nominal isi ulang tidak valid. Masukkan jumlah yang positif.");
        }
    }
}