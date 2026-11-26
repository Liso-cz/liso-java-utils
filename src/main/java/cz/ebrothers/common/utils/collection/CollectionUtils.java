package cz.ebrothers.common.utils;

import java.util.Collections;
import java.util.List;

/**
 * User: Jan Fryblik
 * Date: 6/10/15
 * Time: 7:25 PM
 */
public final class CollectionUtils {

    private CollectionUtils() {

    }

    public static <T> T getFirstItem(List<T> list) {
        if (list.isEmpty()) return null;

        return list.get(0);
    }
    public static <T> T getLastItem(List<T> list) {
        if (list.isEmpty()) return null;

        return list.get(list.size() - 1);
    }

    public static <T> boolean isFirstItem(List<T> list, T item) {
        if (list.isEmpty()) return false;

        final T firstItem = getFirstItem(list);
        if (firstItem != null) {
            return firstItem.equals(item);
        } else {
            return item == null;
        }
    }
    public static <T> boolean isLastItem(List<T> list, T item) {
        if (list.isEmpty()) return false;

        T lastItem = getLastItem(list);
        if (lastItem != null) {
            return lastItem.equals(item);
        } else {
            return item == null;
        }
    }

    public static <T> void removeLastItem(List<T> list) {
        int lastIndex = list.size() - 1;
        list.remove(lastIndex);
    }

    /**
     * Returns {@code true} if the {@code index} is the first or the last index in given {@code list}.
     *
     * @param list
     * @param index
     * @return
     */
    public static boolean isSideIndex(List<?> list, int index) {
        return index == 0 || isLastIndex(list, index);
    }
    public static boolean isLastIndex(List<?> list, int index) {
        return list.size() - 1 == index;
    }

    /**
     * Return next item in list if any.
     * @param list
     * @param index
     * @param <T>
     * @return
     */
    public static <T> T getNext(List<T> list, int index) {
        if (!isLastIndex(list, index)) {
            return list.get(index + 1);
        }

        return null;
    }
    /**
     * Returns prevuos item in list if any.
     * @param list
     * @param index
     * @param <T>
     * @return
     */
    public static <T> T getPrevious(List<T> list, int index) {
        if (index > 0) {
            return list.get(index - 1);
        }

        return null;
    }

    /**
     * Removes all objects at indexes
     *
     * @param list
     * @param indexes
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
