package Task7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class NewPostOffice {
	private Collection<Box> boxes;

    public NewPostOffice() {
        this.boxes = new ArrayList<>();
    }

    public Collection<Box> getListBox() {
        return boxes;
    }

    public static BigDecimal calculateCostOfBox(double weight, double volume, int value) {
        final BigDecimal costPerKg = new BigDecimal("12.0");
        final BigDecimal costPerM3 = new BigDecimal("100.0");
        final BigDecimal valueCoefficient = new BigDecimal("0.05");

        BigDecimal weightCost = costPerKg.multiply(BigDecimal.valueOf(weight));
        BigDecimal volumeCost = costPerM3.multiply(BigDecimal.valueOf(volume));
        BigDecimal valueCost = valueCoefficient.multiply(BigDecimal.valueOf(value));

        return weightCost.add(volumeCost).add(valueCost);
    }

    public Collection<Box> deliveryBoxToRecipient(String recipient) {
        Collection<Box> deliveredBoxes = new ArrayList<>();
        Iterator<Box> iterator = boxes.iterator();

        while (iterator.hasNext()) {
            Box box = iterator.next();
            if (box.getRecipient().equals(recipient)) {
                deliveredBoxes.add(box);
                iterator.remove();
            }
        }

        return deliveredBoxes;
    }

    public void declineCostOfBox(double percent) {
        Iterator<Box> iterator = boxes.iterator();
        BigDecimal declineFactor = BigDecimal.valueOf(1 - percent / 100);

        while (iterator.hasNext()) {
            Box box = iterator.next();
            BigDecimal newCost = box.getShippingCost().multiply(declineFactor);
            box.setShippingCost(newCost);
        }
    }

    public boolean addBox(String sender, String recipient, double weight, double volume, int value) {
        try {
            Box box = new Box(sender, recipient, weight, volume, value);
            boxes.add(box);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}


