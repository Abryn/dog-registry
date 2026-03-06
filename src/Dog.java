// Albin Phillips, alph9665

public class Dog {
    private static final double DACHSHUND_BREED_TAIL_LENGTH = 3.7;
    private static final double WEIGHT_DIVISOR = 100.0;
    private static final double WEIGHT_ROUND_MULTIPLIER = 100;
    private static final double TAIL_LENGTH_DIVISOR = 10.0;
    
    private static final String[] DACHSHUND_BREED_VARIANTS = {"tax", "dachshund", "mäyräkoira", "teckel"};

    private String name;
    private String breed;
    private int age;
    private int weight;

    private Owner owner;

    public Dog(String name, String breed, int age, int weight) {
        this.name = formatName(name);
        this.breed = formatName(breed);
        this.age = age;
        this.weight = weight;
    }

    private String formatName(String name) {
        String firstLetter = name.substring(0, 1).toUpperCase();
        String remainingLetters = name.substring(1).toLowerCase();
        String formattedName = firstLetter + remainingLetters;
        
        return formattedName;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }

    public int getWeight() {
        return weight;
    }

    public double getTailLength() {
        double tailLength = age * (weight / TAIL_LENGTH_DIVISOR);

        for (String dachshundBreed : DACHSHUND_BREED_VARIANTS) {
            if (dachshundBreed.equals(breed.toLowerCase())) {
                tailLength = DACHSHUND_BREED_TAIL_LENGTH;
            } else {
                tailLength = Math.round(tailLength * WEIGHT_ROUND_MULTIPLIER) / WEIGHT_DIVISOR;
            }
        }

        return tailLength;
    }

    public void increaseDogAge(int amount) {
        if (amount > 0) {
            age += amount;
            if (age < 0) {
                age = Integer.MAX_VALUE;
            }
        }
    }

    public boolean setOwner(Owner ownerToSet) {
        if (owner == null && ownerToSet != null) {
            if (!ownerToSet.getDogs().contains(this)) {
                ownerToSet.addDog(this);
            }
            
            owner = ownerToSet;
            return true;
        }
        
        if (owner != null && ownerToSet == null) {
            if (owner.getDogs().contains(this)) {
                owner.removeDog(this);
            }
            
            owner = null;
            return true;
        }

        return false;
    }

    public Owner getOwner() {
        return owner;
    }
    
    @Override
    public String toString() {
        return "Name: " + name + "\nBreed: " + breed + "\nAge: " + age + "\nWeight: " + weight + "\nTail length: " + getTailLength() + "\nOwner: " + getOwner();
    }
}
