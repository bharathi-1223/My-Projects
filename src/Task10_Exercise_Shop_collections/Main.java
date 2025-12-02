package Task10_Exercise_Shop_collections;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Shop shop = new Shop(5);

	        System.out.println("Initial state");
	        shop.print();

	        shop.setCashBoxState(0, CashBox.State.ENABLED);
	        shop.setCashBoxState(2, CashBox.State.ENABLED);
	        shop.setCashBoxState(4, CashBox.State.ENABLED);
	        System.out.println("Enable cboxes 0, 2, 4");
	        shop.print();

	        shop.addBuyer(new Buyer("A"));
	        shop.addBuyer(new Buyer("B"));
	        shop.addBuyer(new Buyer("C"));
	        shop.addBuyer(new Buyer("D"));
	        shop.addBuyer(new Buyer("E"));
	        System.out.println("Add 5 buyers");
	        shop.print();

	        shop.addBuyer(new Buyer("F"));
	        shop.addBuyer(new Buyer("G"));
	        shop.addBuyer(new Buyer("H"));
	        shop.addBuyer(new Buyer("I"));
	        shop.addBuyer(new Buyer("J"));
	        shop.addBuyer(new Buyer("K"));
	        shop.addBuyer(new Buyer("L"));
	        shop.addBuyer(new Buyer("M"));
	        System.out.println("Add 8 buyers (total 13 buyers)");
	        shop.print();

	        shop.setCashBoxState(2, CashBox.State.IS_CLOSING);
	        System.out.println("Set cbox #2 is closing");
	        shop.print();

	        shop.tact();
	        System.out.println("Do 1 tact");
	        shop.print();

	        shop.setCashBoxState(1, CashBox.State.ENABLED);
	        shop.addBuyer(new Buyer("N"));
	        shop.addBuyer(new Buyer("O"));
	        shop.addBuyer(new Buyer("P"));
	        shop.addBuyer(new Buyer("Q"));
	        shop.addBuyer(new Buyer("R"));
	        shop.addBuyer(new Buyer("S"));
	        shop.addBuyer(new Buyer("T"));
	        System.out.println("Enable cbox #1, add 7 buyers");
	        shop.print();

	        shop.setCashBoxState(3, CashBox.State.ENABLED);
	        shop.tact();
	        System.out.println("Enable cbox #3, do 1 tact");
	        shop.print();

	        shop.tact();
	        System.out.println("Do 1 tact");
	        shop.print();

	        shop.tact();
	        System.out.println("Do 1 tact");
	        shop.print();
	    
	}

}
