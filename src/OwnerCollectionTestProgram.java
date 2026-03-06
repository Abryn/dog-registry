public class OwnerCollectionTestProgram {
    public static void main(String[] arclsgs) {
        
        Owner testOwner4 = new Owner("Jeff");
        
        /* Owner testOwner5 = new Owner("Yesh");
        Owner testOwner6 = new Owner("Pulse");
        Owner testOwner7 = new Owner("Richard");
        Owner testOwner8 = new Owner("Steph");
        Owner testOwner9 = new Owner("Connor");
        Owner testOwner10 = new Owner("Trent");
        Owner testOwner11 = new Owner("Clark"); */

        Owner testOwner1 = new Owner("Albin");
        Owner testOwner2 = new Owner("Mike");
        Owner testOwner3 = new Owner("Tron");

        OwnerCollection myCollection = new OwnerCollection();

        myCollection.addOwner(testOwner1);
        myCollection.addOwner(testOwner2);
        myCollection.addOwner(testOwner3);

        for (Owner owner : myCollection.getOwners()) {
            System.out.println(owner);
        }

        myCollection.removeOwner("Albin");
        myCollection.removeOwner("Mike");
        myCollection.removeOwner("Tron");
        myCollection.addOwner(testOwner4);

        for (Owner owner : myCollection.getOwners()) {
            System.out.println(owner);
        }
    }
}
