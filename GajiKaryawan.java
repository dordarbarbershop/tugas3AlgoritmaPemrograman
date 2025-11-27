import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args) {

        // Array gaji golongan A, B, C
        int[] gaji = { 5000000, 6500000, 9500000 };

        // Array persen lembur
        int[] persenLembur = { 30, 32, 34, 36, 38 };

        Scanner input = new Scanner(System.in);

        // Input golongan
        System.out.print("Masukkan Golongan (A/B/C): ");
        String gol = input.next().toUpperCase();

        int idx = -1;

        // Tentukan index golongan menggunakan IF
        if (gol.equals("A")) {
            idx = 0;
        } else if (gol.equals("B")) {
            idx = 1;
        } else if (gol.equals("C")) {
            idx = 2;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        int gajiPokok = gaji[idx];

        // Input jam lembur
        System.out.print("Masukkan Jam Lembur: ");
        int jam = input.nextInt();

        // Tentukan persen lembur
        int persen;
        if (jam == 1) {
            persen = persenLembur[0];
        } else if (jam == 2) {
            persen = persenLembur[1];
        } else if (jam == 3) {
            persen = persenLembur[2];
        } else if (jam == 4) {
            persen = persenLembur[3];
        } else if (jam >= 5) {
            persen = persenLembur[4];
        } else {
            persen = 0;
        }

        // Hitung gaji lembur
        double gajiLembur = gajiPokok * persen / 100.0;

        // Hitung total gaji
        double totalGaji = gajiPokok + gajiLembur;

        // Output hasil
        System.out.println("\n====== HASIL PERHITUNGAN ======");
        System.out.println("Golongan         : " + gol);
        System.out.println("Gaji Pokok       : Rp " + gajiPokok);
        System.out.println("Jam Lembur       : " + jam);
        System.out.println("Persen Lembur    : " + persen + "%");
        System.out.println("Gaji Lembur      : Rp " + gajiLembur);
        System.out.println("Total Gaji       : Rp " + totalGaji);
    }
}
