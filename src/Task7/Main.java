package Task7;

import java.util.Collection;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NewPostOffice postOffice = new NewPostOffice();

		postOffice.addBox("Alice", "Bob", 5.0, 0.1, 100);
		postOffice.addBox("Charlie", "Dave", 10.0, 0.2, 200);
		postOffice.addBox("Eve", "Frank", 15.0, 0.15, 300);

		System.out.println("All boxes in the post office:");
		for (Box box : postOffice.getListBox()) {
			System.out.println("Sender: " + box.getSender() + ", Recipient: " + box.getRecipient() + ", Weight: "
					+ box.getWeight() + ", Volume: " + box.getVolume() + ", Value: " + box.getValue()
					+ ", Shipping Cost: " + box.getShippingCost());
		}

		Collection<Box> deliveredBoxes = postOffice.deliveryBoxToRecipient("Dave");
		System.out.println("\nDelivered boxes to Dave:");
		for (Box box : deliveredBoxes) {
			System.out.println("Sender: " + box.getSender() + ", Recipient: " + box.getRecipient() + ", Weight: "
					+ box.getWeight() + ", Volume: " + box.getVolume() + ", Value: " + box.getValue()
					+ ", Shipping Cost: " + box.getShippingCost());
		}

		System.out.println("\nRemaining boxes in the post office:");
		for (Box box : postOffice.getListBox()) {
			System.out.println("Sender: " + box.getSender() + ", Recipient: " + box.getRecipient() + ", Weight: "
					+ box.getWeight() + ", Volume: " + box.getVolume() + ", Value: " + box.getValue()
					+ ", Shipping Cost: " + box.getShippingCost());
		}

		postOffice.declineCostOfBox(10.0);
		System.out.println("\nBoxes in the post office after declining cost by 10%:");
		for (Box box : postOffice.getListBox()) {
			System.out.println("Sender: " + box.getSender() + ", Recipient: " + box.getRecipient() + ", Weight: "
					+ box.getWeight() + ", Volume: " + box.getVolume() + ", Value: " + box.getValue()
					+ ", Shipping Cost: " + box.getShippingCost());
		}
	}

}
