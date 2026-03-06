/**
 * Demonstrationsprogram för när olika saker händer när ett program körs.
 */
public class WhenThingsAreaDoneDemo {

	static String ss = getVariableValue("ss");

	String iss = getVariableValue("iss");

	public WhenThingsAreaDoneDemo() {
		System.out.println("Konstruktorn körs");
	}

	public static void main(String[] args) {
		System.out.println("main-metoden startad");
		new WhenThingsAreaDoneDemo();
		System.out.println("main-metoden avslutad");
	}

	private static String getVariableValue(String variable) {
		String value = variable + " får sitt värde";
		System.out.println(value);
		return value;
	}

}
