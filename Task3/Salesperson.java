public class Salesperson implements Comparable {
    private String firstName, lastName;
    private int totalSales;

    public Salesperson(String first, String last, int sales) {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public String toString() {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    // Melengkapi compareTo
    public int compareTo(Object other) {
        Salesperson otherSales = (Salesperson) other;
        int result;

        // Bandingkan total sales
        if (this.totalSales != otherSales.totalSales) {
            result = this.totalSales - otherSales.totalSales;
        } else {
            // Jika sales sama, bandingkan nama belakang (alfabet)
            // Kita pakai kebalikannya karena sorting kita descending
            result = otherSales.lastName.compareTo(this.lastName);
            if (result == 0) {
                result = otherSales.firstName.compareTo(this.firstName);
            }
        }
        return result;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getSales() { return String.valueOf(totalSales); }
}