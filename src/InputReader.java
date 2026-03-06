// Albin Phillips, alph9665

import java.util.Scanner;
import java.io.InputStream;
import java.util.ArrayList;

public class InputReader {
    private static ArrayList<InputStream> usedInputStreams = new ArrayList<>();
    private Scanner input;

    public InputReader() {
        this(System.in);
    }

    public InputReader(InputStream inputStream) {
        if (usedInputStreams.contains(inputStream)) {
            throw new IllegalStateException("Error: input stream already exists");
        }

        usedInputStreams.add(inputStream);
        this.input = new Scanner(inputStream);
    }
    
    public int readInt(String question) {
        promptUser(question);
        int integerToReturn = input.nextInt();
        input.nextLine();

        return integerToReturn;
    }

    public double readDouble(String question) {
        promptUser(question);
        double doubleToReturn = input.nextDouble();
        input.nextLine();

        return doubleToReturn;
    }

    public String readString(String question) {
        promptUser(question);
        String stringToReturn = input.nextLine();
        
        return stringToReturn;
    }

    private void promptUser(String question) {
        System.out.print(question + "?> ");
    }
}
