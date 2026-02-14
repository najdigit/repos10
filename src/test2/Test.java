package test2;

public class Test {

	public static void main(String[] args) {
		    Paiement p1 = new CarteBancaire();
	        Paiement p2 = new Paypal();

	        p1.payer(1000);
	        p2.payer(500);

	}

}
