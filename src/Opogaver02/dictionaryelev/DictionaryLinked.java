package Opogaver02.dictionaryelev;

public class DictionaryLinked<K, V> implements Dictionary<K, V> {

	private Node start;
	private int size;

	/**
	 * HashingMap constructor comment.
	 */

	public DictionaryLinked() {
		start = new Node();
		size = 0;
	}

	@Override
	public V get(K key) {
		Node current = start;
		while (current != null) {
			if (current.key != null && current.key.equals(key)) {
				return current.value;
			}
			current = current.next;
		}
		return null;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public V put(K key, V value) {
		// Check if key already exists
		Node current = start;
		while (current != null) {
			if (current.key != null && current.key.equals(key)) {
				V oldValue = current.value;
				current.value = value;
				return oldValue;
			}
			current = current.next;
		}

		// Key doesn't exist, add new node at the beginning
		Node newNode = new Node();
		newNode.key = key;
		newNode.value = value;
		newNode.next = start;
		start = newNode;
		size++;
		return null;
	}

	@Override
	public V remove(K key) {
		if (start == null) {
			return null;
		}

		// If removing the first node
		if (start.key != null && start.key.equals(key)) {
			System.out.println("Fjerner " + start.value + " fra listen");
			V removedValue = start.value;
			start = start.next;
			size--;
			return removedValue;
		}

		// Remove from middle or end
		Node current = start;
		while (current.next != null) {
			if (current.next.key != null && current.next.key.equals(key)) {
				System.out.println("Fjerner " + current.next.value + " fra listen");
				V removedValue = current.next.value;
				current.next = current.next.next;
				size--;
				return removedValue;
			}
			current = current.next;
		}
		return null;
	}

	@Override
	public int size() {
		return size;
	}

	private class Node {
		Node next;
		K key;
		V value;
	}

}
