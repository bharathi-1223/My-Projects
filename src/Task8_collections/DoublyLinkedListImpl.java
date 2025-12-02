package Task8_collections;

import java.util.Optional;

public class DoublyLinkedListImpl implements DoublyLinkedList {

	private Node head;
	private Node tail;

	public DoublyLinkedListImpl() {
		this.head = null;
		this.tail = null;
	}

	private static class Node {
		Object element;
		Node prev;
		Node next;

		Node(Object element) {
			this.element = element;
			this.prev = null;
			this.next = null;
		}
	}

	@Override
	public boolean addFirst(Object element) {
		if (element == null) {
			throw new NullPointerException();
		}
		Node newNode = new Node(element);
		if (head == null) {
			head = tail = newNode;
		} else {
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}
		return true;
	}

	@Override
	public boolean addLast(Object element) {
		if (element == null) {
			throw new NullPointerException();
		}
		Node newNode = new Node(element);
		if (tail == null) {
			head = tail = newNode;
		} else {
			newNode.prev = tail;
			tail.next = newNode;
			tail = newNode;
		}
		return true;
	}

	@Override
	public boolean delete(int index) {
		if (index < 0) {
			throw new IndexOutOfBoundsException();
		}
		Node current = head;
		for (int i = 0; i < index; i++) {
			if (current == null) {
				throw new IndexOutOfBoundsException();
			}
			current = current.next;
		}
		if (current == null) {
			throw new IndexOutOfBoundsException();
		}
		if (current.prev != null) {
			current.prev.next = current.next;
		} else {
			head = current.next;
		}
		if (current.next != null) {
			current.next.prev = current.prev;
		} else {
			tail = current.prev;
		}
		return true;
	}

	@Override
	public Optional<Object> remove(Object element) {
		if (element == null) {
			throw new NullPointerException();
		}
		Node current = head;
		while (current != null) {
			if (current.element.equals(element)) {
				if (current.prev != null) {
					current.prev.next = current.next;
				} else {
					head = current.next;
				}
				if (current.next != null) {
					current.next.prev = current.prev;
				} else {
					tail = current.prev;
				}
				return Optional.of(current.element);
			}
			current = current.next;
		}
		return Optional.empty();
	}

	@Override
	public boolean set(int index, Object element) {
		if (element == null) {
			throw new NullPointerException();
		}
		if (index < 0) {
			throw new IndexOutOfBoundsException();
		}
		Node current = head;
		for (int i = 0; i < index; i++) {
			if (current == null) {
				throw new IndexOutOfBoundsException();
			}
			current = current.next;
		}
		if (current == null) {
			throw new IndexOutOfBoundsException();
		}
		current.element = element;
		return true;
	}

	@Override
	public int size() {
		int count = 0;
		Node current = head;
		while (current != null) {
			count++;
			current = current.next;
		}
		return count;
	}

	@Override
	public Object[] toArray() {
		int size = size();
		Object[] array = new Object[size];
		Node current = head;
		for (int i = 0; i < size; i++) {
			array[i] = current.element;
			current = current.next;
		}
		return array;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		Node current = head;
		while (current != null) {
			sb.append(current.element.toString());
			if (current.next != null) {
				sb.append(" ");
			}
			current = current.next;
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		DoublyLinkedListImpl list = new DoublyLinkedListImpl();

		// Add elements to the list
		list.addFirst("C");
		list.addFirst("B");
		list.addFirst("A");
		list.addLast("D");
		list.addLast("E");

		System.out.println("List after adding elements: " + list);

		list.delete(2);
		System.out.println("List after deleting element at index 2: " + list);

		list.remove("B");
		System.out.println("List after removing element 'B': " + list);

		list.set(1, "Z");
		System.out.println("List after setting element at index 1 to 'Z': " + list);

		System.out.println("Size of the list: " + list.size());

		Object[] array = list.toArray();
		System.out.print("Array representation of the list: ");
		for (Object obj : array) {
			System.out.print(obj + " ");
		}
		System.out.println();
	}
}
