// Albin Phillips, alph9665

public class DogTailComparatorTestProgram {
    public static void main(String[] args) {
        Dog dogA = new Dog("MArK", "Pug", 10, 20); // 20.0
        Dog dogB = new Dog("MArK", "Tax", 1, 20); // 3.7

        DogTailComparator comparator = new DogTailComparator();
        int compareValue = comparator.compare(dogA, dogB);

        System.out.println(dogA.getTailLength());
        System.out.println(dogB.getTailLength());
        System.out.println(compareValue);
    }
}
