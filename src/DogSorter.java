// Albin Phillips, alph9665

import java.util.ArrayList;
import java.util.Comparator;

public class DogSorter {
    private static void swapDogs(ArrayList<Dog> dogArrayList, int a, int b) {
        Dog dogA = dogArrayList.get(a);
        Dog dogB = dogArrayList.get(b);

        dogArrayList.set(a, dogB);
        dogArrayList.set(b, dogA);
    }

    private static int nextDog(Comparator<Dog> dogComparator, ArrayList<Dog> dogArrayList, int startIndex) {
        int minimumIndex = startIndex;

        for (int i = startIndex + 1; i < dogArrayList.size(); i++) {
            if (dogComparator.compare(dogArrayList.get(minimumIndex), dogArrayList.get(i)) > 0) { 
                minimumIndex = i;
            }
        }
        
        return minimumIndex;
    }

    public static int sortDogs(Comparator<Dog> dogComparator, ArrayList<Dog> dogArrayList) {
        int swapAmount = 0;

        for (int i = 0; i < dogArrayList.size(); i++) {
            int currentMinIndex = nextDog(dogComparator, dogArrayList, i);

            if (currentMinIndex != i) {
                swapDogs(dogArrayList, i, currentMinIndex);
                swapAmount++;
            }
        }
        
        return swapAmount;
    }
}
