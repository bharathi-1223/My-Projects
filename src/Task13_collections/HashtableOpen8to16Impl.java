package Task13_collections;


public class HashtableOpen8to16Impl implements HashtableOpen8to16 {
	private static final int INITIAL_CAPACITY = 8;
	private static final int MAX_CAPACITY = 16;
	private static final double LOAD_FACTOR = 0.75;
	private static final double SHRINK_FACTOR = 0.25;

	private int capacity;
	private int size;
	private Entry[] table;

	public HashtableOpen8to16Impl() {
		this.capacity = INITIAL_CAPACITY;
		this.size = 0;
		this.table = new Entry[capacity];
	}

	private static class Entry {
		int key;
		Object value;

		Entry(int key, Object value) {
			this.key = key;
			this.value = value;
		}
	}

	@Override
	public void insert(int key, Object value) {
		if (size >= capacity * LOAD_FACTOR) {
			resize(capacity * 2);
		}

		int index = findIndex(key);
		if (table[index] == null) {
			table[index] = new Entry(key, value);
			size++;
		} else {
			table[index].value = value;
		}
	}

	@Override
	public Object search(int key) {
		int index = findIndex(key);
		return table[index] != null ? table[index].value : null;
	}

	@Override
	public void remove(int key) {
		int index = findIndex(key);
		if (table[index] != null) {
			table[index] = null;
			size--;

			if (size > 0 && size <= capacity * SHRINK_FACTOR) {
				resize(capacity / 2);
			}
		}
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public int[] keys() {
		int[] keys = new int[size];
		int count = 0;
		for (Entry entry : table) {
			if (entry != null) {
				keys[count++] = entry.key;
			}
		}
		return keys;
	}

	//linear probing
	private int findIndex(int key) {
		int index = key % capacity;
		while (table[index] != null && table[index].key != key) {
			index = (index + 1) % capacity;
		}
		return index;
	}

	private void resize(int newCapacity) {
		if (newCapacity < INITIAL_CAPACITY) {
			newCapacity = INITIAL_CAPACITY;
		} else if (newCapacity > MAX_CAPACITY) {
			throw new IllegalStateException("Maximum capacity reached");
		}

		Entry[] oldTable = table;
		table = new Entry[newCapacity];
		capacity = newCapacity;
		size = 0;

		for (Entry entry : oldTable) {
			if (entry != null) {
				insert(entry.key, entry.value);
			}
		}
	}
}
