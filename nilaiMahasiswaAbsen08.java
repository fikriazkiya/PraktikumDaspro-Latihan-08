import java.util.Scanner;

public class nilaiMahasiswaAbsen08 {
     // Membaca nilai 0-100, ulangi jika tidak valid
    public static double inputNilai(Scanner sc, String label) {
        double nilai;
        while (true) {
            System.out.print(label + ": ");
            nilai = Double.parseDouble(sc.nextLine().trim());
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
        }
    }

    // NA = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    // LULUS jika NA > 50
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis");
            double uts = inputNilai(sc, "Nilai UTS");
            double uas = inputNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("--- " + nama + " ---");
            System.out.println("Rata-rata Tugas : " + rataTugas);
            System.out.println("Nilai Akhir     : " + na);
            System.out.println("Status          : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("\nTambah mahasiswa? (y/t): ");
            lagi = sc.nextLine().trim();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP KELAS ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}