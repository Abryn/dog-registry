// Albin Phillips, alph9665

import java.util.ArrayList;

public class DogCollectionTestProgram {

    public static void main(String[] arclsgs) {
        Dog testDog1 = new Dog("Kevin", "Pug", 2, 19);
        Dog testDog2 = new Dog("Alex", "Bulldog", 10, 35);

        new Dog("Mike", "Pug", 1, 15);       
        new Dog("Lenny", "Bulldog", 4, 28);
        new Dog("Ron", "Pclug", 1, 10);
        new Dog("Jeff", "Dachshund", 9, 30);

        DogCollection myCollection = new DogCollection();

        myCollection.addDog(testDog1);
        myCollection.addDog(testDog2);

        System.out.println(myCollection.getDogs());
    }
}
