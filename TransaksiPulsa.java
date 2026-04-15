import java.util.Scanner; // Import harus di baris paling atas

public class TransaksiPulsa {
    public static void main(String[] args) {
        // Menggunakan try-with-resources agar Scanner otomatis tertutup (tidak kuning lagi)
        try (Scanner input = new Scanner(System.in)) {
            
            System.out.println("===============================");
            System.out.println("   APLIKASI JUAL PULSA MURAH   ");
            System.out.println("===============================");

            // 1. Input Nomor HP
            System.out.print("Masukkan Nomor HP: ");
            String nomorHP = input.nextLine();

            // 2. Daftar Harga
            System.out.println("\nPilih Nominal Pulsa:");
            System.out.println("1. Pulsa 5.000  (Harga: Rp 7.000)");
            System.out.println("2. Pulsa 10.000 (Harga: Rp 12.000)");
            System.out.println("3. Pulsa 20.000 (Harga: Rp 22.000)");
            System.out.print("Masukkan pilihan (1/2/3): ");
            int pilihan = input.nextInt();

            // 3. Logika Penentuan Harga
            int harga = 0;
            String nominal = "";

            if (pilihan == 1) {
                nominal = "5.000";
                harga = 7000;
            } else if (pilihan == 2) {
                nominal = "10.000";
                harga = 12000;
            } else if (pilihan == 3) {
                nominal = "20.000";
                harga = 22000;
            } else {
                System.out.println("Pilihan tidak tersedia!");
                return; // Berhenti jika pilihan salah
            }

            // 4. Proses Pembayaran
            System.out.println("\nTotal yang harus dibayar: Rp " + harga);
            System.out.print("Masukkan jumlah uang tunai: Rp ");
            int uangBayar = input.nextInt();

            if (uangBayar < harga) {
                System.out.println("Maaf, uang Anda tidak cukup!");
            } else {
                int kembalian = uangBayar - harga;
                
                // 5. Cetak Struk Sederhana
                System.out.println("\n========= STRUK TRANSAKSI =========");
                System.out.println("Nomor HP    : " + nomorHP);
                System.out.println("Nominal     : " + nominal);
                System.out.println("Harga       : Rp " + harga);
                System.out.println("Bayar       : Rp " + uangBayar);
                System.out.println("Kembalian   : Rp " + kembalian);
                System.out.println("Status      : BERHASIL");
                System.out.println("===================================");
            }
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan input!");
        }
    }
}
