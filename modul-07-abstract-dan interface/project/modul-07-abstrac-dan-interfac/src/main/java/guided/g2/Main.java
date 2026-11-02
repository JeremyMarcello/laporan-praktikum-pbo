package guided.g2;

public class Main {
    public static void main(String[] args) {
        Payable[] items = {
            new Invoice("Monitor LED", 2, 150000),
            new SalariedEmployee("Jeremy Marcello", 5000000)
        };

        for (Payable item : items) {
            System.out.println("Jumlah yang perlu dibayar: " + item.getPaymentAmount());
        }
    }
}
