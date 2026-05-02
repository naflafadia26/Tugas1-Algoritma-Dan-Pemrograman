import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char golongan;
        int jamLembur;
        double gajiPokok = 0;
        double gajiLembur = 0;
        double total;

        System.out.print("Masukkan Golongan (A/B/C): ");
        golongan = input.next().charAt(0);

        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        }

        switch (jamLembur) {
            case 1:
                gajiLembur = gajiPokok * 0.30;
                break;
            case 2:
                gajiLembur = gajiPokok * 0.32;
                break;
            case 3:
                gajiLembur = gajiPokok * 0.34;
                break;
            case 4:
                gajiLembur = gajiPokok * 0.36;
                break;
            default:
                if (jamLembur >= 5) {
                    gajiLembur = gajiPokok * 0.38;
                }
        }

        total = gajiPokok + gajiLembur;

        System.out.println("Total Penghasilan: Rp " + total);
    }
}