import java.util.Scanner;

public class PegawaiAbsen08 {
    // buat mengembalikan jam kerja terbanyak dalam sehari untuk satu pegawai
    public static int cariJamTerbanyak(int[] jamKerja) {
        int jamKerjaTerbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > jamKerjaTerbanyak) {
                jamKerjaTerbanyak = jamKerja[i];
            }
        }
        return jamKerjaTerbanyak;
    }

    // pegawai lembur jika total jam kerja > 40
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = Integer.parseInt(sc.nextLine().trim());

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        // nginput data pegawai dan jam kerja per hari
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int nilai;
                while (true) {
                    System.out.print("  Jam kerja hari " + (j + 1) + ": ");
                    nilai = Integer.parseInt(sc.nextLine().trim());
                    if (nilai >= 0 && nilai <= 12) {
                        break;
                    }
                    System.out.println("  Jam tidak valid, ulangi!");
                }
                jam[i][j] = nilai;
            }
        }

        // menampilkan hasil tiap pegawai
        System.out.println("\n=== REKAP TIAP PEGAWAI ===");
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPegawai += jam[i][j];
                totalPerHari[j] += jam[i][j];
            }

            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println(nama[i]);
            System.out.println("  Total jam kerja : " + totalPegawai);
            System.out.println("  Jam terbanyak   : " + terbanyak);
            System.out.println("  Status          : " + status);
        }

        // total jam kerja pegawai per hari dan hari tertinggi
        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + " : " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}