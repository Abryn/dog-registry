// Albin Phillips, alph9665

import java.util.Comparator;

public class DogTailNameComparator implements Comparator<Dog> {
    private DogTailComparator tailComparator = new DogTailComparator();
    private DogNameComparator nameComparator = new DogNameComparator();

    public int compare(Dog a, Dog b) {
        int tailComparison = tailComparator.compare(a, b);
        
        if (tailComparison != 0) {
            return tailComparison;
        }

        return nameComparator.compare(a, b);
    }
}
