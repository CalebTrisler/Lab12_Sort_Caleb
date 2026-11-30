import java.util.Comparator;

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
		// System.out.println(list);
		list = quicksort(list, 0, list.size() - 1);
		// System.out.println(list);
	}
	private static <E extends Comparable<E>> IndexedUnsortedList<E> quicksort(IndexedUnsortedList<E> list, int startIndex, int endIndex) {
		// TODO: Implement recursive quicksort algorithm
		if(list.size() == 1) return list; // Base case
		if(startIndex < 0 || endIndex >= list.size() || startIndex > endIndex) return list;

		// System.out.println(list);

		E pivot = list.get(endIndex);
		IndexedUnsortedList<E> smaller = newList();
		IndexedUnsortedList<E> larger = newList();
		for(int i = startIndex; i < endIndex; i++) {
			E element = list.get(i);
			if(element.compareTo(pivot) < 0) {
				smaller.add(element);
			} else {
				larger.add(list.get(i));
			}
		}
		smaller = quicksort(smaller, 0, smaller.size() - 1);
		larger = quicksort(larger, 0, larger.size() - 1);

		// System.out.println("Smaller: " + smaller);
		// System.out.println("Pivot: " + pivot);

		// Combine lists
		IndexedUnsortedList<E> newList = smaller;
		newList.addToRear(pivot);
		for(E element : larger) {
			newList.addToRear(element);
		}

		// System.out.println("Sorted list: " + larger);

		return newList;
	}
		
	/**
	 * Quicksort algorithm to sort objects in a list 
	 * that implements the IndexedUnsortedList interface,
	 * using the given Comparator.
	 * DO NOT MODIFY THIS METHOD SIGNATURE
	 * 
	 * @param <E>
	 *            The class of elements in the list
	 * @param list
	 *            The list to be sorted, implements IndexedUnsortedList interface 
	 * @param c
	 *            The Comparator used
	 */
	private static <E> void quicksort(IndexedUnsortedList<E> list, Comparator<E> c) {
		// TODO: Implement recursive quicksort algorithm using Comparator
		
	}
	
}
