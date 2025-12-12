package h1;

public class Bruch {
public int zaehler; public int nenner;

public Bruch(int zaehler, int nenner) {
	this.zaehler = zaehler;
	this.nenner = nenner;}
	
private int ggT(int x, int y) {
	int a = Math.max(x,y), b= Math.min(x, y);
	int c=a%b, d=b;
	for(int i= a; c>0; i=d) {
		d= b;
		c= i%d;
		b = c;
		
	} return d;
}
public void shorten() {
	if(nenner == 0) {System.out.println("Division durch 0 nicht möglich");
	}
	else{int ggT1 = ggT(zaehler,nenner);
	this.zaehler= zaehler / ggT1;
	this.nenner = nenner / ggT1;}
}

public boolean hasSameValueAs(Bruch b) {
	 Bruch BruchKopie = new Bruch (this.zaehler,this.nenner);
	b.shorten();
	BruchKopie.shorten();
	if (b.zaehler == this.zaehler && b.nenner == this.nenner ) {return true;}
	return false;
}
}

