package cz.ebrothers.common.utils.javafx;

import javafx.geometry.Bounds;
import javafx.scene.Node;

import java.util.Comparator;

/**
 * Sorts JavaFX nodes according to their total used area.
 *
 * User: Liso_cz Date: 25.2.2015 Time: 9:33
 */
public class NodeAreaComparator implements Comparator<Node>
{
	private boolean descending;

	/**
	 * Creates a comparator that sorts nodes by their total used area.
	 *
	 * @param descending {@code true} for descending order, {@code false} for ascending
	 */
	public NodeAreaComparator(boolean descending) {
		this.descending = descending;
	}

	/**
	 * Compares two nodes by their total used area.
	 *
	 * @param node1 the first node
	 * @param node2 the second node
	 * @return a negative integer, zero, or a positive integer depending on the area comparison
	 */
	@Override
	public int compare(Node node1, Node node2) {
		Bounds node1Bounds = node1.getLayoutBounds();
		Bounds node2Bounds = node2.getLayoutBounds();

		double node1Area = node1Bounds.getWidth() * node1Bounds.getHeight();
		double node2Area = node2Bounds.getWidth() * node2Bounds.getHeight();

		if (node1Area > node2Area)
			return descending ? -1 : 1;
		else if (node1Area == node2Area)
			return 0;

		return descending ? 1 : -1;
	}
}
