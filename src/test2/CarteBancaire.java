package test2;

public class CarteBancaire implements Paiement {
	 @Override
	 public void payer(double montant) {
	        System.out.println("Paiement par carte : " + montant);
	    }

}
