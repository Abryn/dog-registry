// Albin Phillips, alph9665

public class DogRegister {

    private static final String REGISTER_NEW_OWNER = "REGISTER NEW OWNER";
    private static final String REMOVE_OWNER = "REMOVE OWNER";
    private static final String LIST_OWNERS = "LIST OWNERS";
    private static final String REGISTER_NEW_DOG = "REGISTER NEW DOG";
    private static final String REMOVE_DOG = "REMOVE DOG";
    private static final String LIST_DOGS = "LIST DOGS";
    private static final String INCREASE_AGE = "INCREASE AGE";
    private static final String GIVE_DOG_TO_OWNER = "GIVE DOG TO OWNER";
    private static final String REMOVE_DOG_FROM_OWNER = "REMOVE DOG FROM OWNER";
    private static final String EXIT_COMMAND = "EXIT";

    private InputReader input = new InputReader(); 
    private DogCollection dogCollection = new DogCollection();
    private OwnerCollection ownerCollection = new OwnerCollection();

    private void start() {
        initializeProgram();
        runCommandLoop();
        shutDown();
    }

    private void initializeProgram() {
        System.out.println("Initializing program");
    }

    private void runCommandLoop() {
        String command;

        System.out.println("Running command loop");

        do {
            command = readCommand().toUpperCase();
            handleCommand(command);
        } while (!command.equals(EXIT_COMMAND));
    }

    private String readCommand() {
        return input.readString("\nEnter command");
    }

    private void handleCommand(String command) {
        switch(command) {
            case REGISTER_NEW_OWNER:
                registerNewOwner();
                break;
            case REMOVE_OWNER:
                removeOwner();
                break;
            case LIST_OWNERS:
                listOwners();
                break;
            case REGISTER_NEW_DOG:
                registerNewDog();
                break;
            case REMOVE_DOG:
                removeDog();
                break;
            case LIST_DOGS:
                listDogs();
                break;
            case INCREASE_AGE:
                increaseAge();
                break;
            case GIVE_DOG_TO_OWNER:
                giveDogToOwner();
                break;
            case REMOVE_DOG_FROM_OWNER:
                removeDogFromOwner();
                break;
            case EXIT_COMMAND:
                break;
            default:
                System.out.println("Error: invalid command.");
        }
    }

    private void registerNewOwner() {
        String ownerName = getNonBlankString("Enter owner name");
        
        Owner ownerToRegister = new Owner(ownerName);

        handleResult(ownerCollection.addOwner(ownerToRegister), ownerName, "owner", "has been added to the register", "already exists"); 
    }

    private void removeOwner() {
        if (isEmptyCollection(ownerCollection)) {
            return;
        }

        String ownerName = getNonBlankString("Enter owner name");

        if (ownerCollection.containsOwner(ownerName)) {
            Owner owner = ownerCollection.getOwner(ownerName);

            if (!owner.getDogs().isEmpty()) {
                for (Dog ownedDog : owner.getDogs()) {
                    owner.removeDog(ownedDog);
                    dogCollection.removeDog(ownedDog);
                }
            }
        }
        
        handleResult(ownerCollection.removeOwner(ownerName), ownerName, "owner", "has been removed from the register", "doesn't exist");
    }

    private void listOwners() {
        if (isEmptyCollection(ownerCollection)) {
            return;
        }

        for (Owner owner : ownerCollection.getOwners()) {
            System.out.print("Owner: " + owner.getName());

            if (!owner.getDogs().isEmpty()) {
                printDogsOfOwner(owner);
            }
            
            System.out.println();
        }
    }

    private void registerNewDog() {
        String dogName = getNonBlankString("Enter dog name");

        if (dogCollection.containsDog(dogName)) {
            System.out.println("Error: The dog " + dogName + " already exists");
            return;
        }

        String dogBreed = getNonBlankString("Enter dog breed");

        int dogAge = input.readInt("Enter dog age");
        int dogWeight = input.readInt("Enter dog weight");

        Dog dogToRegister = new Dog(dogName, dogBreed, dogAge, dogWeight);
        dogCollection.addDog(dogToRegister);

        System.out.println("The dog " + dogName + " has been added to the register");
    }

    private void removeDog() {
        boolean emptyDogCollection = isEmptyCollection(dogCollection);

        if (emptyDogCollection) {
            return;
        }

        String dogName = getNonBlankString("Enter dog name");

        Dog dog = dogCollection.getDog(dogName);

        if (dog != null && dog.getOwner() != null) {
            Owner owner = ownerCollection.getOwner(dog.getOwner().getName());
            if (owner != null) {
                owner.removeDog(dog);
            }
        }

        boolean success = dogCollection.removeDog(dogName);

        handleResult(success, dogName, "dog", "has been removed from the register", "doesn't exist");
    }
    
    private void listDogs() {
        boolean emptyDogCollection = isEmptyCollection(dogCollection);

        if (emptyDogCollection) {
            return;
        }

        double minimumTailLength = input.readDouble("Enter minimum tail length");

        for (Dog dog : dogCollection.getDogsWithMinimumTailLength(minimumTailLength)) {
            printDogInfo(dog);
        }
    }

    private void increaseAge() {
        if (dogCollection.getDogs().isEmpty()) {
            System.out.println("Error: No dogs in register");
            return;
        }

        String dogName = getNonBlankString("Enter dog name");
        boolean success = dogCollection.containsDog(capitalizeFirstLetter(dogName)); // succeeded?

        if (success) {
            Dog targetDog = dogCollection.getDog(capitalizeFirstLetter(dogName));
            targetDog.increaseDogAge(1);
        }
        
        handleResult(success, dogName, "dog", "is now one year older", "doesn't exist");
    }

    private void giveDogToOwner() {
        if (isEmptyCollection(dogCollection) || isEmptyCollection(ownerCollection)) {
            return;
        }

        String dogName = getNonBlankString("Enter dog name");

        if (!dogCollection.containsDog(dogName)) {
            System.out.println("Error: The dog " + dogName + " doesn't exist");
            return;
        }

        Dog dogToBeGiven = dogCollection.getDog(dogName);

        if (dogToBeGiven.getOwner() != null) {
            System.out.println("Error: The dog " + dogName + " already has an owner");
            return;
        }

        String ownerName = getNonBlankString("Enter owner name");

        if (!ownerCollection.containsOwner(ownerName)) {
            System.out.println("Error: The owner " + ownerName + " doesn't exist");
            return;
        }

        Owner ownerToGiveDog = ownerCollection.getOwner(ownerName); 
        ownerToGiveDog.addDog(dogToBeGiven);
        
        System.out.println("The dog " + dogName + " is now owned by " + ownerName);
    }

    private void removeDogFromOwner() {
        if (isEmptyCollection(dogCollection) || isEmptyCollection(ownerCollection)) {
            return;
        }

        String dogName = getNonBlankString("Enter dog name");

        Dog dogToBeRemoved = dogCollection.getDog(dogName);
        boolean success = false;

        if (dogToBeRemoved != null && dogToBeRemoved.getOwner() != null) {
            dogToBeRemoved.setOwner(null);
            success = true;
        }

        handleResult(success, dogName, "dog", "now has no owner", "doesn't exist or has no owner");
    }

// Hjälpmetoder

    private boolean isBlankString(String stringToCheck) {
        if (stringToCheck.isBlank()) {
            System.out.println("Error: A blank string is not allowed, try again");
            return true;
        }
        
        return false;
    }

    private void handleResult(boolean success, String name, String dogOrOwner,  String successMessage, String errorMessage) {
        if (success) {
            System.out.println("The " + dogOrOwner + " " + name + " " + successMessage);
        } else {
            System.out.println("Error: The " + dogOrOwner + " " + name + " " + errorMessage);
        }
    }

    private String capitalizeFirstLetter(String name) {
        String firstLetter = name.substring(0, 1).toUpperCase();
        String remainingLetters = name.substring(1).toLowerCase();

        name = firstLetter + remainingLetters;

        return name;
    }

    private boolean isEmptyCollection(DogCollection dogCollection) {    
        if (dogCollection.getDogs().isEmpty()) {
            System.out.println("Error: No dogs in register");
            return true;
        }

        return false;
    }

    private boolean isEmptyCollection(OwnerCollection ownerCollection) {
        if (ownerCollection.getOwners().isEmpty()) {
            System.out.println("Error: No owners in register");
            return true;
        }

        return false;
    }

    private void printDogsOfOwner(Owner owner) {
        System.out.print(", Dogs: ");
        for (Dog dog : owner.getDogs()) {
            System.out.print(dog.getName() + ", ");
        }
    }

    private String getNonBlankString(String question) {
        String nameToValidate;
        boolean isBlankName;

        do {
            nameToValidate = input.readString(question);

            isBlankName = isBlankString(nameToValidate);

        } while(isBlankName);

        return capitalizeFirstLetter(nameToValidate);
    }

    private void printDogInfo(Dog dog) {
        System.out.print("Name: " + dog.getName());
        System.out.print(", Breed: " + dog.getBreed());
        System.out.print(", Age: " + dog.getAge());
        System.out.print(", Weight: " + dog.getWeight());
        System.out.print(", Tail: " + dog.getTailLength());

        if (dog.getOwner() != null) {
            System.out.print(", Owner: " + dog.getOwner().getName());
        }

        System.out.println();
    }

// Slut av hjälpmetoder

    private void shutDown() {
        System.out.println("Shutting down");
    }
    public static void main(String[] args) {
        new DogRegister().start();
    }
}
