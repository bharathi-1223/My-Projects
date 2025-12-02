package Task15_collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NewPostOfficeManagementImpl implements NewPostOfficeManagement {
    private final List<Box> boxes;

    public NewPostOfficeManagementImpl() {
        this.boxes = new ArrayList<>();
    }

    public void addBox(Box box) {
        boxes.add(box);
    }

    @Override
    public Optional<Box> getBoxById(int id) {
        Collections.sort(boxes, Comparator.comparingInt(Box::getId));
        int index = Collections.binarySearch(boxes, new Box("", "", 0, 0, 0, "", "") {
            @Override
            public int getId() {
                return id;
            }
        }, Comparator.comparingInt(Box::getId));
        if (index >= 0) {
            return Optional.of(boxes.get(index));
        }
        return Optional.empty();
    }

    @Override
    public String getDescSortedBoxesByWeight() {
        List<Box> sortedBoxes = new ArrayList<>(boxes);
        sortedBoxes.sort(Comparator.comparingDouble(Box::getWeight).reversed());
        StringBuilder result = new StringBuilder();
        for (Box box : sortedBoxes) {
            result.append(box).append("\n");
        }
        return result.toString();
    }

    @Override
    public String getAscSortedBoxesByCost() {
        List<Box> sortedBoxes = new ArrayList<>(boxes);
        sortedBoxes.sort(Comparator.comparingDouble(Box::getCost));
        StringBuilder result = new StringBuilder();
        for (Box box : sortedBoxes) {
            result.append(box).append("\n");
        }
        return result.toString();
    }

    @Override
    public List<Box> getBoxesByRecipient(String recipient) {
        if (recipient == null) {
            throw new NullPointerException("Recipient cannot be null");
        }
        List<Box> recipientBoxes = new ArrayList<>();
        for (Box box : boxes) {
            if (recipient.equals(box.getRecipient())) {
                recipientBoxes.add(box);
            }
        }
        Collections.sort(recipientBoxes, Comparator.comparingInt(Box::getId));
        return recipientBoxes;
    }
}

