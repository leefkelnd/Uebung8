package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bruch b = new Bruch(245, 24);
		Bruch c = new Bruch(245, 10);
		
		//int result = b.ggT(245,35);
		//System.out.println(result);
		b.shorten();
		System.out.println(b.zaehler + "/" + b.nenner);
		System.out.println(b.hasSameValueAs(c));
	}

}
