public class SavingsAccount3 {
    public String name;
    public double balance;
    public double interestRate;
    
    // Constructor tanpa parameter
    public SavingsAccount3() {
    }
    
    // Method untuk deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit : Rp " + amount);
            System.out.println("Saldo setelah deposit : Rp " + balance);
        } else {
            System.out.println("Jumlah deposit harus positif");
        }
    }
    
    // Method untuk penarikan
    public boolean withdraw(double amount) {
        System.out.println("Anda Melakukan Penarikan");
        System.out.println("Jumlah Penarikan : Rp " + amount);
        
        if (amount <= 0) {
            System.out.println("Jumlah penarikan harus positif");
            return false;
        }
        
        if (amount > balance) {
            System.out.println("Maaf Saldo anda Tidak cukup");
            System.out.println("Saldo Anda Sekarang : Rp " + balance);
            return false;
        }
        
        // Batasan penarikan
        if (amount > 150000) {
            System.out.println("Maaf Anda Tidak Berhasil Karena Melebihi Maximum Penarikan yaitu Rp 150.000");
            return false;
        }
        
        balance -= amount;
        System.out.println("Anda Berhasil melakukan penarikan");
        System.out.println("Saldo anda sekarang : Rp " + balance);
        return true;
    }
    
    // Method untuk menghitung bunga
    public double calcInterest() {
        return balance * interestRate;
    }
    
    // Method untuk menampilkan informasi customer
    public void displayCustomer() {
        System.out.println("Nama Customer : " + name);
        System.out.println("Saldo : Rp " + balance);
        System.out.println("Suku Bunga : " + (interestRate * 100) + "%");
        System.out.println("Total Bunga : Rp " + calcInterest());

    
}
    }