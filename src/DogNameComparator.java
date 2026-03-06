// Albin Phillips, alph9665

import java.util.Comparator;

public class DogNameComparator implements Comparator<Dog> {
    public int compare(Dog a, Dog b) {
        String dogAName = a.getName();
        String dogBName = b.getName();

        return dogAName.compareTo(dogBName);
    }
}
