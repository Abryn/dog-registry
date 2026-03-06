// Albin Phillips, alph9665

import java.util.ArrayList;

public class Owner implements Comparable<Owner> {
    private String name;
    private ArrayList<Dog> ownedDogs = new ArrayList<>();

    public Owner(String name) {
        if (name.equals("")) {
            this.name = "EMPTYSTRING";
        } else {
            String firstLetter = name.substring(0, 1).toUpperCase();
            String remainingLetters = name.substring(1).toLowerCase();

            this.name = firstLetter + remainingLetters;
        }
    }

    public String getName() {
        return name;
    }

    public int compareTo(Owner other) {
        if (name == null || other.name == null) {
            return 0;
        }
        
        return name.compareTo(other.name);
    }

    public boolean addDog(Dog dogToAdd) {
        if (dogToAdd != null && dogToAdd.getOwner() == null) {
            if (!ownedDogs.contains(dogToAdd)) {
                ownedDogs.add(dogToAdd);
            }
            dogToAdd.setOwner(this);
            return true;
        }

        return false;
    }

    public boolean removeDog(Dog dogToRemove) {
        if (dogToRemove.getOwner() != null) {
            if (ownedDogs.contains(dogToRemove)) {
                ownedDogs.remove(dogToRemove);
            }
            dogToRemove.setOwner(null);
            return true;
        }
        
        return false;
    }

    public ArrayList<Dog> getDogs() {
        ArrayList<Dog> copyOfOwnedDogs = new ArrayList<>(ownedDogs);
        DogNameComparator dogNameComparator = new DogNameComparator();
        
        DogSorter.sortDogs(dogNameComparator, copyOfOwnedDogs);

        return copyOfOwnedDogs;
    }
    
    @Override
    public String toString() {
        String stringOfOwnedDogs = "\nOwned dogs: ";

        for (Dog dog : this.getDogs()) {
            stringOfOwnedDogs += dog.getName() + ", ";
        }

        return getName() + stringOfOwnedDogs;
    }
}