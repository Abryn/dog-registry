// Albin Phillips, alph9665

public class OwnerTestProgram {
    public static void main(String[] args) {

        Owner owner = new Owner("albin");
        Dog dog1 = new Dog("Kevin", "Pug", 2, 19);
        Dog dog2 = new Dog("Alex", "Poodle", 2, 19);
        Dog dog3 = new Dog("Ben", "Bulldog", 2, 19);

        owner.addDog(dog1);
        owner.addDog(dog3);
        owner.addDog(dog2);

        System.out.println(owner.getDogs());
    }
}