// Albin Phillips, alph9665

import java.util.ArrayList;

public class DogCollection {
    private ArrayList<Dog> dogs = new ArrayList<>();

    public boolean addDog(Dog dog) {
        String dogName = dog.getName();

        boolean checkedDog = containsDog(dogName);

        if (!checkedDog) {
            dogs.add(dog);
            return true;
        }

        return false;
    }

    public boolean removeDog(String dogName) {
        for (int i = 0; i < dogs.size(); i++) {
            if (dogs.get(i).getName().equals(dogName)) {
                if (dogs.get(i).getOwner() == null) {
                    dogs.remove(dogs.get(i));
                    return true;
                }
            }
        }

        return false;
    }

    public boolean removeDog(Dog dogToRemove) {
        if (!containsDog(dogToRemove) || dogToRemove.getOwner() != null) {
            return false;
        }

        dogs.remove(dogToRemove);

        return true;
    }

    public boolean containsDog(String dogName) {
        for (Dog dog : dogs) {
            if (dogName.equals(dog.getName())) {
                return true;
            }
        }

        return false;
    }

    public boolean containsDog(Dog dogToCheck) {
        for (Dog dog : dogs) {
            if (dogToCheck == dog) {
                return true;
            }
        }

        return false;
    }

    public Dog getDog(String dogName) {
        for (Dog dog : dogs) {
            if (dog.getName().equals(dogName)) {
                return dog;
            }
        }

        return null;
    }

    public ArrayList<Dog> getDogs() {
        ArrayList<Dog> copyOfDogsNameSorted = new ArrayList<>(dogs);
        DogNameComparator dogNameComparator = new DogNameComparator();

        DogSorter.sortDogs(dogNameComparator, copyOfDogsNameSorted);

        return copyOfDogsNameSorted;
    }

    public ArrayList<Dog> getDogsWithMinimumTailLength(double tailLength) {
        ArrayList<Dog> copyOfDogsTailNameSorted = new ArrayList<>(dogs);
        DogTailNameComparator dogTailNameComparator = new DogTailNameComparator();

        DogSorter.sortDogs(dogTailNameComparator, copyOfDogsTailNameSorted);

        for (Dog dog : dogs) {
            if (dog.getTailLength() < tailLength) {
                copyOfDogsTailNameSorted.remove(dog);
            }
        }

        return copyOfDogsTailNameSorted;
    }
}
