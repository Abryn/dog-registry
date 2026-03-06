// Albin Phillips, alph9665

import java.util.*;

public class HR4_2_2ClosingScannerDemo {

	public static void main(String[] args) {
		ArrayList<Integer> data = new ArrayList<>();

		Scanner input = new Scanner(System.in);

		for (int i = 1; i <= 3; i++) {
			System.out.printf("Skriv heltal nr %d: ", i);
			data.add(input.nextInt());
		}

		input.close();

		System.out.println("Du skrev in: ");
		System.out.println(data);
	}

}
