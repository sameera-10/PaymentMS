package Payment;

public class UpiPayment extends Pay{
	@Override
	public void pay(double amount) {
		System.out.println("UPI Payment Successfully");
		System.out.println("Amount Paid: "+amount);
	}

}
