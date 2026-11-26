package cz.ebrothers.common.utils.collection;

import java.util.Collections;
import java.util.List;

/**
 * Utility methods for working with lists.
 *
 * User: Liso_cz
 * Date: 6/10/15
 * Time: 7:25 PM
 */
public final class CollectionUtils {

	private CollectionUtils() {

	}

	/**
	 * Returns the first item in the given list.
	 *
	 * @param list the list to read from
	 * @param <T>  the type of items in the list
	 * @return the first item, or {@code null} if the list is empty
	 */
	public static <T> T getFirstItem(List<T> list) {
		if (list.isEmpty()) return null;

		return list.get(0);
	}

	/**
	 * Returns the last item in the given list.
	 *
	 * @param list the list to read from
	 * @param <T>  the type of items in the list
	 * @return the last item, or {@code null} if the list is empty
	 */
	public static <T> T getLastItem(List<T> list) {
		if (list.isEmpty()) return null;

		return list.get(list.size() - 1);
	}

	/**
	 * Checks whether the given item is the first item in the list.
	 *
	 * @param list the list to check
	 * @param item the item to compare
	 * @param <T>  the type of items in the list
	 * @return {@code true} if the item is the first item in the list
	 */
	public static <T> boolean isFirstItem(List<T> list, T item) {
		if (list.isEmpty()) return false;

		final T firstItem = getFirstItem(list);
		if (firstItem != null) {
			return firstItem.equals(item);
		} else {
			return item == null;
		}
	}

	/**
	 * Checks whether the given item is the last item in the list.
	 *
	 * @param list the list to check
	 * @param item the item to compare
	 * @param <T>  the type of items in the list
	 * @return {@code true} if the item is the last item in the list
	 */
	public static <T> boolean isLastItem(List<T> list, T item) {
		if (list.isEmpty()) return false;

		T lastItem = getLastItem(list);
		if (lastItem != null) {
			return lastItem.equals(item);
		} else {
			return item == null;
		}
	}

	/**
	 * Removes the last item from the given list.
	 *
	 * @param list the list to modify
	 * @param <T>  the type of items in the list
	 */
	public static <T> void removeLastItem(List<T> list) {
		int lastIndex = list.size() - 1;
		list.remove(lastIndex);
	}

	/**
	 * Returns {@code true} if the {@code index} is the first or the last index in given {@code list}.
	 *
	 * @param list  the list to check
	 * @param index the index to check
	 * @return {@code true} if the index is the first or the last index
	 */
	public static boolean isSideIndex(List<?> list, int index) {
		return index == 0 || isLastIndex(list, index);
	}

	/**
	 * Returns {@code true} if the given index is the last index in the list.
	 *
	 * @param list  the list to check
	 * @param index the index to check
	 * @return {@code true} if the index is the last index
	 */
	public static boolean isLastIndex(List<?> list, int index) {
		return list.size() - 1 == index;
	}

	/**
	 * Returns the next item in the list after the given index, if any.
	 *
	 * @param list  the list to read from
	 * @param index the index of the current item
	 * @param <T>   the type of items in the list
	 * @return the next item, or {@code null} if there is no next item
	 */
	public static <T> T getNext(List<T> list, int index) {
		if (!isLastIndex(list, index)) {
			return list.get(index + 1);
		}

		return null;
	}

	/**
	 * Returns the previous item in the list before the given index, if any.
	 *
	 * @param list  the list to read from
	 * @param index the index of the current item
	 * @param <T>   the type of items in the list
	 * @return the previous item, or {@code null} if there is no previous item
	 */
	public static <T> T getPrevious(List<T> list, int index) {
		if (index > 0) {
			return list.get(index - 1);
		}

		return null;
	}

	/**
	 * Removes all objects at the given indexes.
	 *
	 * @param list    the list to modify
	 * @param indexes the indexes of the objects to remove
	 */
	public static void removeAtIndexes(List<?> list, List<Integer> indexes) {
		// sort from smaller to larger
		Collections.sort(indexes);

		// we need to removing from the end of array
		Collections.reverse(indexes);

		for (Integer idx : indexes) {
			list.remove((int) idx);
		}
	}
}
