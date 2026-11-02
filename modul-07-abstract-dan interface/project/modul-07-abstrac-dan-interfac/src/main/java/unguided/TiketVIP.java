package unguided;

public class TiketVIP extends TiketBioskop {
    private final double biayaFasilitasVIP;

    public TiketVIP(String judulFilm, double hargaDasar,
            int jumlahKursi, double biayaFasilitasVIP) {
        super(judulFilm, hargaDasar, jumlahKursi);
        this.biayaFasilitasVIP = biayaFasilitasVIP;
    }

    public double getBiayaFasilitasVIP() {
        return biayaFasilitasVIP;
    }

    @Override
    public double hitungTotalBayar() {
        return (getHargaDasar() + biayaFasilitasVIP) * getJumlahKursi();
    }

    @Override
    public String getNamaTransaksi() {
        double hargaPerKursi = getHargaDasar() + biayaFasilitasVIP;
        return "Tiket VIP Premiere - " + getJudulFilm()
                + " (" + getJumlahKursi() + " x Rp" + hargaPerKursi + ")";
    }
}
