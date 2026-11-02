package guided.g3;

public class Main {
    public static void main(String[] args) {
        Payable.logTransaction("Sistem pembayaran diinisialisasi.");

        Payable[] items = {
            new Invoice("RAM DDR5 16GB", 2, 2000000),
            new SalariedEmployee("Jeremy Marcello", 5000000)
        };

        for (Payable item : items) {
            item.printReceipt();
        }

        Payable.logTransaction("Transaksi selesai diproses.");
    }
}
