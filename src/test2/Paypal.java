package test2;

public class Paypal implements Paiement {

	@Override
	public void payer(double montant) {
		 
		        System.out.println("Paiement par Paypal : " + montant);
		    

	}

}
