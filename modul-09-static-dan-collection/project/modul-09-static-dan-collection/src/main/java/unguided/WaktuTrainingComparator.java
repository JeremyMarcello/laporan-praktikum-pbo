package unguided;

import java.util.Comparator;

public class WaktuTrainingComparator implements Comparator<HasilEksperimen> {
    @Override
    public int compare(HasilEksperimen pertama, HasilEksperimen kedua) {
        return Integer.compare(pertama.getWaktuTraining(), kedua.getWaktuTraining());
    }
}
