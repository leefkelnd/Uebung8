package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println(shortenToLowerCase("Hallo",3));
	}
public static String shortenToLowerCase(String input, int shortenBy) {
	if (shortenBy < input.length()) {
		input = input.substring(0, input.length() - shortenBy);
		return input.toLowerCase();
	} else {return "";
}
}}
