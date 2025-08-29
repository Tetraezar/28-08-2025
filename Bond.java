public class Bond {
    public String name;
    public double balance;
    public double rate;
    public int term;
    public int monthsRemaining;

    public void setTermAndRate(int t) {
        if (t >= 0 && t < 12) {
            rate = 0.005;
        } else if (t >= 12 && t < 24) {
            rate = 0.010;
        } else if (t >= 24 && t < 36) {
            rate = 0.015;
        } else if (t >= 36 && t < 48) {
            rate = 0.020;
        } else if (t >= 48 && t <= 60) {
            rate = 0.025;
        } else {
            System.out.println("Invalid Term");
            t = 0;
        }
        term = t;
        monthsRemaining = t;
        System.out.println("Bond '" + name + "' ditetapkan dengan termin " + term + " bulan dan suku bunga " + (rate * 100) + "%");
    }

    public void earnInterest() {
        if (monthsRemaining > 0) {
            double interest = balance * rate / 12;
            balance += interest;
            monthsRemaining--;
            System.out.println("Bond '" + name + "' mendapatkan bunga:");
            System.out.println("Bunga bulan ini: Rp " + interest);
            System.out.println("Balance: Rp " + balance);
            System.out.println("Rate: " + (rate * 100) + "%");
            System.out.println("Months Remaining: " + monthsRemaining);
        } else {
            System.out.println("Bond '" + name + "' telah jatuh tempo (matured)");
        }
    }

    // Method untuk menampilkan info bond
    public void displayBondInfo() {
        System.out.println("=== Informasi Bond ===");
        System.out.println("Nama: " + name);
        System.out.println("Balance: Rp " + balance);
        System.out.println("Suku Bunga: " + (rate * 100) + "%");
        System.out.println("Termin: " + term + " bulan");
        System.out.println("Months Remaining: " + monthsRemaining);
    }
}