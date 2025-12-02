package Task10_Exercise_Shop_collections;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class Shop {
    private List<CashBox> cashBoxes;

    public Shop(int n) {
        cashBoxes = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            cashBoxes.add(new CashBox(i));
        }
    }

    public void print() {
        for (CashBox cashBox : cashBoxes) {
            System.out.println(cashBox);
        }
        System.out.println("==============");
    }

    public void addBuyer(Buyer buyer) {
        CashBox targetCashBox = null;
        int minQueueSize = Integer.MAX_VALUE;

        for (CashBox cashBox : cashBoxes) {
            if (cashBox.inState(CashBox.State.ENABLED) && cashBox.getQueue().size() < minQueueSize) {
                minQueueSize = cashBox.getQueue().size();
                targetCashBox = cashBox;
            }
        }

        if (targetCashBox != null) {
            targetCashBox.addLast(buyer);
        }
    }

    public CashBox getCashBox(int cboxNumber) {
        return cashBoxes.get(cboxNumber);
    }

    public void setCashBoxState(int cboxNumber, CashBox.State state) {
        CashBox cashBox = cashBoxes.get(cboxNumber);
        cashBox.setState(state);
        if (state == CashBox.State.ENABLED) {
            balance();
        }
    }

    public void tact() {
        for (CashBox cashBox : cashBoxes) {
            cashBox.serveBuyer();
        }
        balance();
    }

    private void balance() {
        List<Buyer> defectorBuyers = new LinkedList<>();
        int totalBuyers = 0;
        int enabledCount = 0;

        for (CashBox cashBox : cashBoxes) {
            if (cashBox.inState(CashBox.State.ENABLED)) {
                totalBuyers += cashBox.getQueue().size();
                enabledCount++;
            }
        }

        int minQueueSize = totalBuyers / enabledCount;
        int maxQueueSize = minQueueSize + 1;
        int excessBuyers = totalBuyers % enabledCount;

        for (CashBox cashBox : cashBoxes) {
            if (cashBox.inState(CashBox.State.ENABLED)) {
                while (cashBox.getQueue().size() > maxQueueSize) {
               defectorBuyers.add(cashBox.removeLast());
                }
            }
        }

        for (CashBox cashBox : cashBoxes) {
            if (cashBox.inState(CashBox.State.ENABLED)) {
                while (cashBox.getQueue().size() < minQueueSize) {
                    cashBox.addLast(defectorBuyers.remove(0));
                }
                if (excessBuyers > 0 && cashBox.getQueue().size() == minQueueSize) {
                    cashBox.addLast(defectorBuyers.remove(0));
                    excessBuyers--;
                }
            }
        }
    }
}