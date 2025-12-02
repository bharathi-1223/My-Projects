package Task10_Exercise_Shop_collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class CashBox {
    public enum State {
        ENABLED, IS_CLOSING, DISABLED
    }

    private int number;
    private State state;
    private Deque<Buyer> queue;

    public CashBox(int number) {
        this.number = number;
        this.state = State.DISABLED;
        this.queue = new ArrayDeque<>();
    }

    public void CashBox1(int i) {
		
	}

	public Deque<Buyer> getQueue() {
        return new ArrayDeque<>(queue);
    }

    public Buyer serveBuyer() {
        if (!queue.isEmpty()) {
            Buyer servedBuyer = queue.pollFirst();
            if (queue.isEmpty() && state == State.IS_CLOSING) {
                state = State.DISABLED;
            }
            return servedBuyer;
        }
        return null;
    }

    public boolean inState(State state) {
        return this.state == state;
    }

    public boolean notInState(State state) {
        return this.state != state;
    }

    public void addLast(Buyer buyer) {
        queue.addLast(buyer);
    }

    public Buyer removeLast() {
        return queue.pollLast();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("#").append(number).append("[");
        switch (state) {
            case ENABLED:
                sb.append("+");
                break;
            case IS_CLOSING:
                sb.append("|");
                break;
            case DISABLED:
                sb.append("-");
                break;
        }
        sb.append("] ");
        for (Buyer buyer : queue) {
            sb.append(buyer);
        }
        return sb.toString();
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }
}