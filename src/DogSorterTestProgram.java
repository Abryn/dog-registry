// Albin Phillips, alph9665

import java.util.ArrayList;

public class DogSorterTestProgram {

    public static void main(String[] arclsgs) {
        ArrayList<Dog> dogTestList = new ArrayList<>();    
        dogTestList.add(new Dog("Kevin", "Pug", 2, 19)); // 3.8
        dogTestList.add(new Dog("John", "Bulldog", 10, 35)); // 35.0
        dogTestList.add(new Dog("Mike", "Pug", 1, 15)); // 1.5          
        dogTestList.add(new Dog("Lenny", "Bulldog", 4, 28)); // 11.2
        dogTestList.add(new Dog("Ron", "Pclug", 1, 10)); // 1.0
        dogTestList.add(new Dog("Jeff", "Dachshund", 9, 30)); // 3.7
        
        System.out.println(dogTestList);

        DogTailComparator tailComparator = new DogTailComparator();

        int iterations = DogSorter.sortDogs(tailComparator, dogTestList);
        
        System.out.println(dogTestList);
        System.out.println(iterations);
    }
}
