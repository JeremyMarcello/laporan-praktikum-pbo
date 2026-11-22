package unguided;

public class HasilEksperimen implements Comparable<HasilEksperimen> {
    private static int jumlahEksperimen;

    private final String namaModel;
    private final double akurasi;
    private final int waktuTraining;

    public HasilEksperimen(String namaModel, double akurasi, int waktuTraining) {
        if (Double.isNaN(akurasi) || akurasi < 0.0 || akurasi > 1.0) {
            throw new IllegalArgumentException("Akurasi harus berada dalam rentang 0 sampai 1.");
        }
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;
        jumlahEksperimen++;
    }

    public String getNamaModel() {
        return namaModel;
    }

    public double getAkurasi() {
        return akurasi;
    }

    public int getWaktuTraining() {
        return waktuTraining;
    }

    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    @Override
    public int compareTo(HasilEksperimen lain) {
        return Double.compare(lain.akurasi, akurasi);
    }

    @Override
    public String toString() {
        return "Model=" + namaModel + ", akurasi=" + akurasi
                + ", waktu=" + waktuTraining + " detik";
    }
}
