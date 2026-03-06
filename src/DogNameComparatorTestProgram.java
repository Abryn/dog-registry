// Albin Phillips, alph9665

public class DogNameComparatorTestProgram {
    public static void main(String[] args) {
        Dog dogA = new Dog("MArK", "Pug", 10, 20);
        Dog dogB = new Dog("Kevin", "Tax", 1, 20);

        DogNameComparator comparator = new DogNameComparator();
        int compareValue = comparator.compare(dogA, dogB);

        System.out.println(compareValue);
    }
}
