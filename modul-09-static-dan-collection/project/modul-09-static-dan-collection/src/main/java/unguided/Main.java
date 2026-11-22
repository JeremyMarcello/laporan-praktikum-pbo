package unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<HasilEksperimen> eksperimen = new ArrayList<>();
        eksperimen.add(new HasilEksperimen("Logistic Regression", 0.82, 12));
        eksperimen.add(new HasilEksperimen("Random Forest", 0.91, 45));
        eksperimen.add(new HasilEksperimen("SVM", 0.87, 60));
        eksperimen.add(new HasilEksperimen("KNN", 0.79, 5));
        eksperimen.add(new HasilEksperimen("Decision Tree", 0.84, 8));

        System.out.println("Jumlah eksperimen: " + HasilEksperimen.getJumlahEksperimen());

        Collections.sort(eksperimen);
        System.out.println("\nSorted by akurasi");
        eksperimen.forEach(System.out::println);

        Collections.sort(eksperimen, new WaktuTrainingComparator());
        System.out.println("\nSorted by waktu training");
        eksperimen.forEach(System.out::println);

        System.out.println("\nModel dengan akurasi minimal 0.85");
        eksperimen.stream()
                .filter(hasil -> hasil.getAkurasi() >= 0.85)
                .forEach(System.out::println);

        System.out.println("\nPencarian model KNN");
        HasilEksperimen knn = eksperimen.stream()
                .filter(hasil -> "KNN".equals(hasil.getNamaModel()))
                .findFirst()
                .orElse(null);
        System.out.println(knn);
    }
}
