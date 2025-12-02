package Task7;

import java.math.BigDecimal;

public class Box {
	
	    private String sender;
	    private String recipient;
	    private double weight;
	    private double volume;
	    private int value;
	    private BigDecimal shippingCost;

	    public Box(String sender, String recipient, double weight, double volume, int value) {
	        if (sender == null || sender.isEmpty() || recipient == null || recipient.isEmpty()) {
	            throw new IllegalArgumentException("Sender and recipient must exist.");
	        }
	        if (weight < 0.5 || weight > 20.0) {
	            throw new IllegalArgumentException("Weight must be between 0.5 and 20 kg.");
	        }
	        if (volume <= 0 || volume >= 0.25) {
	            throw new IllegalArgumentException("Volume must be greater than 0 and less than 0.25 m3.");
	        }
	        if (value <= 0) {
	            throw new IllegalArgumentException("Value must be greater than zero.");
	        }

	        this.sender = sender;
	        this.recipient = recipient;
	        this.weight = weight;
	        this.volume = volume;
	        this.value = value;
	        this.shippingCost = NewPostOffice.calculateCostOfBox(weight, volume, value);
	    }

	    public String getSender() {
	        return sender;
	    }

	    public String getRecipient() {
	        return recipient;
	    }

	    public double getWeight() {
	        return weight;
	    }

	    public double getVolume() {
	        return volume;
	    }

	    public int getValue() {
	        return value;
	    }

	    public BigDecimal getShippingCost() {
	        return shippingCost;
	    }

	    public void setShippingCost(BigDecimal shippingCost) {
	        this.shippingCost = shippingCost;
	    }
	}