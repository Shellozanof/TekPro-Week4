// File: Commission.java

public class Commission extends Hourly {
    private double totalSales;
    private double commissionRate;

    // Constructor dengan 6 parameter
    public Commission(String eName, String eAddress, String ePhone, String socSecNumber, double rate, double commissionRate) {
        // Memanggil constructor dari class parent (Hourly)
        super(eName, eAddress, ePhone, socSecNumber, rate);
        this.commissionRate = commissionRate;
        this.totalSales = 0; // Inisialisasi awal
    }

    // Method untuk menambahkan total penjualan
    public void addSales(double totalSales) {
        this.totalSales += totalSales;
    }

    // Override method pay()
    public double pay() {
        // Memanggil method pay() dari parent (Hourly) untuk gaji pokok
        // Lalu ditambah komisi (total sales * commission rate)
        double payment = super.pay() + (totalSales * commissionRate);
        
        // Reset totalSales kembali ke 0 setelah digaji
        totalSales = 0; 
        
        return payment;
    }

    // Override method toString()
    public String toString() {
        // Memanggil toString() dari parent
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}