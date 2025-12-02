package Oops_Task3;

public class Payment {

	public static void main(String[] args) {

		PaymentProcessor processor = new PaymentProcessor();

		// Valid Credit Card Payment
		CreditCardPayment validCard = new CreditCardPayment("0876542345678", "12/25", "1233");
		processor.process(validCard, 100.0);

		// Invalid Credit Card Payment
		CreditCardPayment invalidCard = new CreditCardPayment("1234567890123456", "01/20", "abc");
		processor.process(invalidCard, 100.0);

		// Valid PayPal Payment
		PaypalPayment validPayPal = new PaypalPayment("user@example.com", "pass123");
		processor.process(validPayPal, 200.0);

		// Invalid PayPal Payment
		PaypalPayment invalidPayPal = new PaypalPayment("invalidEmailFormat", "pass");
		processor.process(invalidPayPal, 200.0);

		// Valid Bank Transfer
		BankTransfer validBankTransfer = new BankTransfer("12987654", "Bank of baroda");
		processor.process(validBankTransfer, 300.0);

		// Invalid Bank Transfer
		BankTransfer invalidBankTransfer = new BankTransfer("abc1234567876", "");
		processor.process(invalidBankTransfer, 300.0);

		// Print transaction history
		for (String transaction : processor.getTransactionHistory()) {
			System.out.println(transaction);
		}

	}
}
