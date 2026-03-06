// Albin Phillips, alph9665

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class OwnerCollection {
    private int arraySize;
    private Owner[] owners = new Owner[0];

    public boolean addOwner(Owner owner) {
        String ownerName = owner.getName();

        boolean checkedOwner = containsOwner(ownerName);
        
        if (!checkedOwner) {
            // Lägger till owner om det finns en tom plats för den redan
            for (int i = 0; i < owners.length; i++) {
                if (owners[i] == null) {
                    owners[i] = owner;
                    return true;
                }
            }
            
            // Lägger till owner om det inte redan finns en plats för den
            if (arraySize == owners.length) {
                owners = Arrays.copyOf(owners, arraySize + 1);
            }

            owners[arraySize] = owner;
            arraySize++;

            return true;
        }

        return false;
    }

    public boolean removeOwner(String ownerName) {
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] != null && owners[i].getName().equals(ownerName)) {
                if (owners[i].getDogs().isEmpty()) {
                    owners[i] = null;
                    return true;
                }
            }
        }
        
        return false;
    }

    public boolean removeOwner(Owner ownerToRemove) {
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] == ownerToRemove && owners[i].getDogs().isEmpty()) {
                owners[i] = null;
                return true;
            }
        }

        return false;
    }

    public boolean containsOwner(String ownerName) {
        for (int i = 0; i < arraySize; i++) {
            Owner owner = owners[i];
            if (owner != null && owner.getName().equals(ownerName)){
                return true;
            }
        }

        return false;
    }

    public boolean containsOwner(Owner ownerToCheck) {
        for (Owner owner : owners) {
            if (owner == ownerToCheck) {
                return true;
            }
        }

        return false;
    }

    public Owner getOwner(String ownerName) {
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] != null && owners[i].getName().equals(ownerName)) {
                return owners[i];
            }
        }

        return null;
    }

    public ArrayList<Owner> getOwners() {
        ArrayList<Owner> ownerArrayToArrayList = new ArrayList<>(Arrays.asList(owners));
        ArrayList<Owner> ownerArrayListWithoutNulls = new ArrayList<>();

        for (Owner owner : ownerArrayToArrayList) {
            if (owner != null) {
                ownerArrayListWithoutNulls.add(owner);
            }
        }

        Collections.sort(ownerArrayListWithoutNulls);

        return ownerArrayListWithoutNulls;
    }
}
