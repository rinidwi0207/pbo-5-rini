import java.util.Scanner;

class Mahasiswa {
    String nim, nama;
    int nilai;
    String grade;

    void hitungGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = "A";
        } else if (nilai >= 70) {
            grade = "B";
        } else if (nilai >= 60) {
            grade = "C";
        } else if (nilai >= 50) {
            grade = "D";
        } else if (nilai >= 0) {
            grade = "E";
        } else {
            grade = "Input salah";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = 4; // sesuai contoh (4 mahasiswa)
        Mahasiswa[] mhs = new Mahasiswa[n];

        int totalNilai = 0;
        int lulus = 0, tidakLulus = 0;
        int countA = 0, countB = 0, countC = 0, countD = 0, countE = 0;

        String namaLulus = "", namaTidakLulus = "";
        String namaA = "", namaB = "", namaC = "", namaD = "", namaE = "";

        // INPUT
        for (int i = 0; i < n; i++) {
            mhs[i] = new Mahasiswa();

            System.out.print("NIM   : ");
            mhs[i].nim = input.nextLine();

            System.out.print("Nama  : ");
            mhs[i].nama = input.nextLine();

            System.out.print("Nilai : ");
            mhs[i].nilai = input.nextInt();
            input.nextLine(); // buang enter

            mhs[i].hitungGrade();
            totalNilai += mhs[i].nilai;

            // Lulus / tidak
            if (mhs[i].nilai >= 60) {
                lulus++;
                namaLulus += mhs[i].nama + ", ";
            } else {
                tidakLulus++;
                namaTidakLulus += mhs[i].nama + ", ";
            }

            // Per grade
            switch (mhs[i].grade) {
                case "A": countA++; namaA += mhs[i].nama + ", "; break;
                case "B": countB++; namaB += mhs[i].nama + ", "; break;
                case "C": countC++; namaC += mhs[i].nama + ", "; break;
                case "D": countD++; namaD += mhs[i].nama + ", "; break;
                case "E": countE++; namaE += mhs[i].nama + ", "; break;
            }
        }

        // OUTPUT DATA
        System.out.println("==========================================");

        for (int i = 0; i < n; i++) {
            System.out.println("NIM   : " + mhs[i].nim);
            System.out.println("Nama  : " + mhs[i].nama);
            System.out.println("Nilai : " + mhs[i].nilai);
            System.out.println("Grade : " + mhs[i].grade);
            System.out.println("==========================================");
        }

        // Hapus koma terakhir
        if (!namaLulus.isEmpty()) namaLulus = namaLulus.substring(0, namaLulus.length() - 2);
        if (!namaTidakLulus.isEmpty()) namaTidakLulus = namaTidakLulus.substring(0, namaTidakLulus.length() - 2);
        if (!namaA.isEmpty()) namaA = namaA.substring(0, namaA.length() - 2);
        if (!namaB.isEmpty()) namaB = namaB.substring(0, namaB.length() - 2);
        if (!namaC.isEmpty()) namaC = namaC.substring(0, namaC.length() - 2);
        if (!namaD.isEmpty()) namaD = namaD.substring(0, namaD.length() - 2);
        if (!namaE.isEmpty()) namaE = namaE.substring(0, namaE.length() - 2);

        double rata = (double) totalNilai / n;

        // OUTPUT AKHIR (SAMA FORMAT)
        System.out.println("Jumlah Mahasiswa : " + n);
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulus + " yaitu " + namaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulus + " yaitu " + namaTidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + countA + " yaitu " + namaA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + countB + " yaitu " + namaB);
        System.out.println("Jumlah Mahasiswa dengan Nilai C = " + countC + " yaitu " + namaC);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + countD + " yaitu " + namaD);
        System.out.println("Jumlah Mahasiswa dengan Nilai E = " + countE + " yaitu " + namaE);
        System.out.println("Rata-rata nilai mahasiswa adalah : " + totalNilai + " / " + n + " = " + rata);
    }
}