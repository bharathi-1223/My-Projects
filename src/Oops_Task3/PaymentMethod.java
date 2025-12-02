package Oops_Task3;

public abstract class PaymentMethod {
	public abstract void processPayment(double amount);

	public boolean validatePaymentDetails() {

		return true;
	}

	public String getPaymentStatus() {

		return "Payment status not available";
	}

}
