package Oops_Task3;

public class BankTransfer extends PaymentMethod {
	private String accountNumber;
	private String bankName;

	public BankTransfer(String accountNumber, String bankName) {
		this.accountNumber = accountNumber;
		this.bankName = bankName;
	}

	@Override
	public void processPayment(double amount) {
		if (!validatePaymentDetails()) {
			System.out.println("Invalid bank transfer details");
		}

		System.out.println("Processing bank transfer of $" + amount);
	}

	@Override
	public boolean validatePaymentDetails() {

		return accountNumber.matches("\\d{10}");
	}

	@Override
	public String getPaymentStatus() {
		return "Bank transfer processed";
	}

}
