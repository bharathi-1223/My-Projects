package Task_05_Hometask_Builder_pattern;

public class BiCycle {
	// Required parameters
	private final String frame;
	private final String wheels;

	// Optional parameters
	private final boolean gears;
	private final boolean doubleStands;
	private final boolean doubleSeats;
	private final boolean carrier;

	private BiCycle(BicycleBuilder builder) {
		this.frame = builder.frame;
		this.wheels = builder.wheels;
		this.gears = builder.gears;
		this.doubleStands = builder.doubleStands;
		this.doubleSeats = builder.doubleSeats;
		this.carrier = builder.carrier;
	}

	public static class BicycleBuilder {
		// Required parameters
		private final String frame;
		private final String wheels;

		// Optional parameters - initialized to default values
		private boolean gears = false;
		private boolean doubleStands = false;
		private boolean doubleSeats = false;
		private boolean carrier = false;

		public BicycleBuilder(String frame, String wheels) {
			this.frame = frame;
			this.wheels = wheels;
		}

		public BicycleBuilder setGears(boolean gears) {
			this.gears = gears;
			return this;
		}

		
		public BicycleBuilder setDoubleStands(boolean doubleStands) {
			this.doubleStands = doubleStands;
			return this;
		}

		public BicycleBuilder setDoubleSeats(boolean doubleSeats) {
			this.doubleSeats = doubleSeats;
			return this;
		}

		public BicycleBuilder setCarrier(boolean carrier) {
			this.carrier = carrier;
			return this;
		}

		public BiCycle build() {
			return new BiCycle(this);
		}
	}

	@Override
	public String toString() {
		return "Bicycle{" + "frame='" + frame + '\'' + ", wheels='" + wheels + '\'' + ", gears=" + gears
				+ ", doubleStands=" + doubleStands + ", doubleSeats=" + doubleSeats + ", carrier=" + carrier + '}';
	}

	public static void main(String[] args) {
		BiCycle bicycle = new BiCycle.BicycleBuilder("Aluminum", "Alloy").setGears(true).setDoubleStands(true)
				.setDoubleSeats(false).setCarrier(true).build();

		System.out.println(bicycle);
	}
}
