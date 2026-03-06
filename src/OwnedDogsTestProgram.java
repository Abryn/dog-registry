public class OwnedDogsTestProgram {
    public static void main(String[] args) {
        Owner owner1 = new Owner("Albin");
        Owner owner2 = new Owner("Mike");
        Dog dog1 = new Dog("Joseph", "Pug", 1, 20);
        Dog dog2 = new Dog("Artin", "Pug", 1, 20);
        Dog dog3 = new Dog("Timo", "Pug", 1, 20);

        dog1.setOwner(owner1);
        owner1.addDog(null);

        System.out.println(owner1.getDogs());

        // owner1.removeDog(dog1);
        // dog1.setOwner(null);
        // System.out.println(owner1.getDogs());
    }
}
