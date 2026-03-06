// Albin Phillips, alph9665

import java.util.Comparator;

public class DogTailComparator implements Comparator<Dog> {
    public int compare(Dog a, Dog b) {
        double dogATailLength = a.getTailLength();
        double dogBTailLength = b.getTailLength();

        if (dogATailLength < dogBTailLength) {
            return -1;
        }
        if (dogATailLength > dogBTailLength) {
            return 1;
        }

        return 0;
    }
}
