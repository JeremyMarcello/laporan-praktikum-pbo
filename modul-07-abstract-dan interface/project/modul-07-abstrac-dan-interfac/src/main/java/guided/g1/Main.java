package guided.g1;

public class Main {
    public static void main(String[] args) {
        SalariedEmployee employee = new SalariedEmployee("Jeremy Marcello", 1000000);
        System.out.println("Nama: " + employee.getName());
        System.out.println("Gaji: Rp" + employee.earnings());
    }
}
