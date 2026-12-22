import java.util.Scanner;

public class Quizdadakan {
    static final int tambahan_mobil_7_kursi = 50000;
    static final int tambahan_motor_sport = 25000;
    static final int minimal_hari_untuk_diskon = 5;
    static final double diskon = 0.10;
    static final int minimal_hari_sewa =  1;
    static final int maksimal_hari_sewa = 30;

    static String[] nama_kendaraan = {
        "Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"
    };
    static String[] jenis_kendaraan = {
        "mobil", "mobil", "motor", "motor", "motor"
    };
    static String[] info_kendaraan = {
        "7 kursi", "5 kursi", "matic", "sport", "sport"
    };
    static int[] harga_sewa_per_hari = {
        350000, 300000, 80000, 150000, 200000
    };
    static int[] unit_kendaraan = {
        3, 0, 5, 3, 2
    };
    static String[] kondisi_kendaraan = {
        "Baik", "Baik", "Baik", "Rusak", "Baik"
    };

    static int transaksi_berhasil = 0;
    static int transaksi_gagal = 0;
    static double total_pendapatan = 0;    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama petugas :");
        String nama_petugas = input.nextLine();

        int pilihan;
        do {
            System.out.println("\n-=== RENTAL KENDARAAN (Petugas : " + nama_petugas + ") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1: 
                    tampilkanDaftar();
                    break;
                case 2:
                    System.out.println("Nama pelanggan : ");
                    String nama_pelanggan = input.nextLine();
                    System.out.println("Nomor kendaraan : ");
                    int nomor_kendaraan = input.nextInt();
                    System.out.println("Lama hari sewa : ");
                    int lama_hari_sewa = input.nextInt();
                    input.nextLine();

                    int indeks = nomor_kendaraan - 1;
                    String statusSyarat = cekSyarat(indeks, lama_hari_sewa);

                    System.out.println();
                    System.out.printf("Pelanggan : %s%n", nama_pelanggan);

                    if (indeks >= 0 && indeks < nama_kendaraan.length) {
                        System.out.printf("Kendaraan : %s (%s, %s)%n",
                        nama_kendaraan[indeks],
                        jenis_kendaraan[indeks],
                        info_kendaraan[indeks]);
                    } else {
                        System.out.printf("Kendaraan : Nomor %d (tidak ditemukan)%n", nomor_kendaraan);
                    }

                    if (statusSyarat.equals("OK")) {
                        int tambahan = hitungTambahan(indeks);
                        double total;
                        if (tambahan > 0) {
                            total = hitungBiaya(harga_sewa_per_hari[indeks], lama_hari_sewa, tambahan);
                        } else {
                            total = hitungBiaya(harga_sewa_per_hari[indeks], lama_hari_sewa);
                        } 

                        unit_kendaraan[indeks]--;
                        transaksi_berhasil++;
                        total_pendapatan += total;

                        System.out.printf("Status    : BERHASIL%n");
                        System.out.printf("Total     : Rp%.0f%n", total);
                        System.out.printf("Sisa unit : %d%n", unit_kendaraan[indeks]);
                    } else {
                        transaksi_gagal++;
                        System.out.printf("Status    : GAGAL (%s)%n", statusSyarat);
                        System.out.printf("Alasan    : %s%n", statusSyarat);
                    }
                    break;
                case 3:
                    tampilakanRekap();
                    break;
                case 0:
                    System.out.println("Selesai");
                    break;
                default:
                    System.out.println("Menu tidak valid");
                    break;
            }
        } while (pilihan != 0);

        input.close();
    }
    
    static void tampilkanDaftar() {
        System.out.printf("%-3s %-16s %-7s %-9s %-9s %-6s %-8s%n",
            "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < nama_kendaraan.length; i++) {
            System.out.printf("%-3d %-16s %-7s %-9s Rp%-9d %-6d %-8s%n",
                (i + 1), 
                nama_kendaraan[i],
                jenis_kendaraan[i],
                info_kendaraan[i],
                harga_sewa_per_hari[i],
                unit_kendaraan[i],
                kondisi_kendaraan[i]);
        }
    }
    static double hitungBiaya(int harga, int lama_hari) {
        double total = harga * lama_hari;
        if (lama_hari >= minimal_hari_untuk_diskon) {
            total -= total * diskon;
        }
        return total;
    }
    static double hitungBiaya(int harga, int lama_hari, int tambahan) {
        return hitungBiaya(harga + tambahan, lama_hari);
    }
    static int hitungTambahan(int indeks) {
        int tambahan = 0;
        if (jenis_kendaraan[indeks].equals("mobil") && info_kendaraan[indeks].equals("7 kursi")) {
            tambahan += tambahan_mobil_7_kursi;
        } else if (jenis_kendaraan[indeks].equals("motor") && info_kendaraan[indeks].equals("sport")) {
            tambahan += tambahan_motor_sport;
        }
        return tambahan;
    }    
    static String cekSyarat(int indeks, int lama_hari) {
        if (indeks < 0 || indeks >= nama_kendaraan.length) {
            return "Kendaraan tidak ditemukan";
        }
        if (unit_kendaraan[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (lama_hari < minimal_hari_sewa || lama_hari > maksimal_hari_sewa) {
            return "Lama hari sewa tidak valid";
        }
        if (kondisi_kendaraan[indeks].equals("Rusak")) {
            return "Kondisi Kendaraan tidak layak ";
        }
        return "OK";
    }    
    static void tampilakanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.printf(" Transaksi berhasil : %d%n ", transaksi_berhasil);
        System.out.printf("Transaksi gagal    : %d%n ", transaksi_gagal);
        System.out.printf("Total pendapatan   : Rp%.0f%n", total_pendapatan);
    }
}