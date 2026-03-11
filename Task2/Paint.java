public class Paint {
    private double coverage; // Berapa kaki persegi yang bisa dicat per galon

    public Paint(double c) {
        coverage = c;
    }

    // Polymorphism: s bisa berupa Sphere, Rectangle, atau Cylinder
    public double amount(Shape s) {
        System.out.println("Computing amount for " + s);
        
        // Rumus: Luas dibagi daya sebar cat
        return s.area() / coverage; 
    }
}