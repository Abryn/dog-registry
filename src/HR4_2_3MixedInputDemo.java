// Albin Phillips, alph9665

import java.util.Scanner;

public class HR4_2_3MixedInputDemo {

	public static void main(String[] args) {
		int i;
		String s;

		Scanner input = new Scanner(System.in);

		System.out.println("Skriv en sträng: ");
		s = input.nextLine();
		System.out.println("Du skrev " + s);

		System.out.println("Skriv ett heltal: ");
		i = input.nextInt();
		input.nextLine();
		System.out.println("Du skrev " + i);

		System.out.println("Skriv ett heltal till: ");
		i = input.nextInt();
		input.nextLine();
		System.out.println("Du skrev " + i);
		
		System.out.println("Skriv en sträng till: ");
		s = input.nextLine();
		System.out.println("Du skrev " + s);

		System.out.println("Skriv ett heltal till: ");
		i = input.nextInt();
		input.nextLine();
		System.out.println("Du skrev " + i);

		System.out.println("Skriv ytterligare en sträng: ");
		s = input.nextLine();
		System.out.println("Du skrev " + s);

		System.out.println("Klart!");

		input.close();
	}

}
