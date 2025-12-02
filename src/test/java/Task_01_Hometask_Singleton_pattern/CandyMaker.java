package Task_01_Hometask_Singleton_pattern;

public class CandyMaker {

	private boolean empty;
	private boolean boiled;

	//constructor
	private CandyMaker() {
		empty = true;
		boiled = false;
	}

	// static inner class loaded only getinstance called
	private static class Instance {
		private static final CandyMaker INSTANCE = new CandyMaker();
	}

	public static CandyMaker getInstance() {
		return Instance.INSTANCE;
	}

	public void fill() {
		if (isEmpty()) {
			empty = false;
			boiled = false;
			System.out.println("Filling the boiler");

		}
	}

	public void drain() {
		if (!isEmpty() && isBoiled()) {

			empty = true;
			System.out.println("Draining the boiled candy");
		}
	}

	public void boil() {
		if (!isEmpty() && !isBoiled()) {

			boiled = true;
			System.out.println("Boiling");
		}
	}

	public boolean isEmpty() {
		return empty;
	}

	public boolean isBoiled() {
		return boiled;
	}
}
