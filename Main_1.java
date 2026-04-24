// Class induk
class Bank {

    // 1. Overloading method
    void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Jumlah: " + jumlah);
    }

    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Bank tujuan: " + bankTujuan);
        System.out.println("Jumlah: " + jumlah);
    }

    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Bank tujuan: " + bankTujuan);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Berita: " + berita);
    }

    // Method suku bunga
    void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // Bonus: biaya transfer
    int hitungBiaya(String bankTujuan) {
        if (bankTujuan.equalsIgnoreCase("BNI")) {
            return 4000;
        } else if (bankTujuan.equalsIgnoreCase("BCA")) {
            return 6500;
        } else {
            return 5000;
        }
    }
}

// Class turunan BNI
class BankBNI extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah 4%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BNI";
        int biaya = hitungBiaya(bankTujuan);

        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Bank tujuan: " + bankTujuan);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Biaya transfer: " + biaya);
    }
}

// Class turunan BCA
class BankBCA extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah 4.5%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BCA";
        int biaya = hitungBiaya(bankTujuan);

        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Bank tujuan: " + bankTujuan);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Biaya transfer: " + biaya);
    }
}

// Main class
public class Main_1 {
    public static void main(String[] args) {

        System.out.println("=== METHOD OVERLOADING ===");
        Bank bank = new Bank();

        bank.transferUang(100000, "123456789");
        System.out.println();

        bank.transferUang(200000, "987654321", "Mandiri");
        System.out.println();

        bank.transferUang(300000, "555666777", "BRI", "Bayar Kuliah");
        System.out.println();

        bank.sukuBunga();

        System.out.println("\n=== METHOD OVERRIDING ===");

        BankBNI bni = new BankBNI();
        bni.sukuBunga();
        bni.transferUang(500000, "111222333", "bebas");

        System.out.println();

        BankBCA bca = new BankBCA();
        bca.sukuBunga();
        bca.transferUang(750000, "444555666", "bebas");
    }
}