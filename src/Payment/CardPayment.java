package Payment;

public class CardPayment extends Pay {
	@Override
	public void pay(double amount) {
		System.out.println("Card Payment Successfully");
		System.out.println("Amount Paid: "+amount);
	}

}
