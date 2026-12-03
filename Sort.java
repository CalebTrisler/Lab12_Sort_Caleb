import java.util.Comparator;
import java.util.Iterator;

/**
 * Class for sorting lists that implement the IndexedUnsortedList interface,
 * using ordering defined by class of objects in list or a Comparator.
 * As written uses Quicksort algorithm.
 *
 * @author CPSC 221 Instructors
 */
public class Sort {	
	/**
	 * Returns a new list that implements the IndexedUnsortedList interface. 
	 * As configured, uses WrappedDLL. Must be changed if using 
	 * your own IUDoubleLinkedList class. 
	 * 
	 * @return a new list that implements the IndexedUnsortedList interface
	 */
	private static <E> IndexedUnsortedList<E> newList() {
		return new WrappedDLL<E>();
	}
	
	/**
	 * Sorts a list that implements the IndexedUnsortedList interface 
	 * using compareTo() method defined by class of objects in list.
	 * DO NOT MODIFY THIS METHOD
	 * 
	 * @param <E>
	 *            The class of elements in the list, must extend Comparable
	 * @param list
	 *            The list to be sorted, implements IndexedUnsortedList interface 
	 * @see IndexedUnsortedList 
	 */
	public static <E extends Comparable<E>> void sort(IndexedUnsortedList<E> list) {
		quicksort(list);
	}

	/**
	 * Sorts a list that implements the IndexedUnsortedList interface 
	 * using given Comparator.
	 * DO NOT MODIFY THIS METHOD
	 * 
	 * @param <E>
	 *            The class of elements in the list
	 * @param list
	 *            The list to be sorted, implements IndexedUnsortedList interface 
	 * @param c
	 *            The Comparator used
	 * @see IndexedUnsortedList 
	 */
	public static <E> void sort(IndexedUnsortedList <E> list, Comparator<E> c) {
		quicksort(list, c);
	}
	
	/**
	 * Quicksort algorithm to sort objects in a list 
	 * that implements the IndexedUnsortedList interface, 
	 * using compareTo() method defined by class of objects in list.
	 * DO NOT MODIFY THIS METHOD SIGNATURE
	 * 
	 * @param <E>
	 *            The class of elements in the list, must extend Comparable
	 * @param list
	 *            The list to be sorted, implements IndexedUnsortedList interface 
	 */
	private static <E extends Comparable<E>> void quicksort(IndexedUnsortedList<E> list) {
		if(list.size() == 1 || list.size() == 0) return; // Base case

		E pivot = list.get(0);
		IndexedUnsortedList<E> smaller = newList();
		IndexedUnsortedList<E> larger = newList();
		// TODO make this faster - Jenna
		for(int i = 1; i <= list.size() - 1; i++) {
			E element = list.get(i);
			if(element.compareTo(pivot) < 0) {
				smaller.add(element);
			} else {
				larger.add(element);
			}
		}
		quicksort(smaller);
		quicksort(larger);

		// Combine lists
		//empty original list of unsorted elements
		while (!list.isEmpty()){
			list.removeFirst();
		}

		//add the sorted smaller elements back in
		while (!smaller.isEmpty()) {
			list.addToRear(smaller.removeFirst());
		}

		//add the pivot in
		list.addToRear(pivot);

		//Add the sorted larger elements back in
		while(!larger.isEmpty()) {
			list.addToRear(larger.removeFirst());
		}

	}
	// private static <E extends Comparable<E>> IndexedUnsortedList<E> quicksort(IndexedUnsortedList<E> list, int startIndex, int endIndex) {

	// }
		
	/**
	 * Quicksort algorithm to sort objects in a list 
	 * that implements the IndexedUnsortedList interface,
	 * using the given Comparator.
	 * DO NOT MODIFY THIS METHOD SIGNATURE
	 * 
	 * @param <E>
	 *            The class of elements in the list
	 * @param list
	 *            The list to be sorted, implements the IndexedUnsortedList interface 
	 * @param c
	 *            The Comparator used
	 */
	private static <E> void quicksort(IndexedUnsortedList<E> list, Comparator<E> c) {
		if(list.size() == 1 || list.size() == 0) return; // Base case

		E pivot = list.get(0);
		IndexedUnsortedList<E> smaller = newList();
		IndexedUnsortedList<E> larger = newList();

		Iterator<E> iterator = list.iterator();
		iterator.next(); // Skip the first element because is the pivot.

		while (iterator.hasNext()) {
			E element = iterator.next();
			if (c.compare(element, pivot) < 0) {
				smaller.add(element);
			} else {
				larger.add(element);
			}
		}
		
		quicksort(smaller, c);
		quicksort(larger, c);

		// Combine lists 
		// TODO make this faster - Aaron & Luis
		int index = 0;
		Iterator<E> smallerIterator = smaller.iterator();
		while (smallerIterator.hasNext()) {
			list.set(index, smallerIterator.next());
			index++;
		}

		list.set(index, pivot);
		index++;

		Iterator<E> largerIterator = larger.iterator();
		while (largerIterator.hasNext()) {
			list.set(index, largerIterator.next());
			index++;
		}
	}
	
}
