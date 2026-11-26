package cz.ebrothers.common.utils;

import cz.ebrothers.common.utils.collection.CollectionUtils;
import cz.ebrothers.common.utils.javafx.FxUtils;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.List;

import static cz.ebrothers.common.utils.javafx.FxUtils.visitChildrenTree;

/**
 * JavaFX utility methods for more comfortable debugging. Such as printing values into console, dummy event binding etc.
 *
 * User: Jan Fryblik Date: 25.3.2015 Time: 16:20
 */
public final class DebugUtils {

	private DebugUtils() {

	}

	/**
	 * Every child is node's tree is colored by different color. Then you can clearly
	 * see boundaries of UI tree.
	 *
	 * @param node Starting point of the node's tree.
	 */
	public static void colorizeNodeTree(Node node) {
		try {
			List<Color> colorList = FxUtils.allColors();

			node.setStyle("-fx-background-color: " + FxUtils.toRGBCode(colorList.get(0)));

			final int[] colorIndex = { 0 };
			visitChildrenTree(node, visitedNode -> {
				colorIndex[0]++;

				Color color = colorList.get(colorIndex[0]);
				visitedNode.setStyle("-fx-background-color: " + FxUtils.toRGBCode(color));
			});
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (IllegalAccessException e) {
			e.printStackTrace();
		}
	}

	public static void printStyleClasses(Node node) {
		ObservableList<String> styleClass = node.getStyleClass();

		String styles = "";
		for (int i = 0; i < styleClass.size(); i++) {
			String style = styleClass.get(i);
			styles += style;

			if (!CollectionUtils.isLastIndex(styleClass, i)) {
				styles += ", ";
			}
		}
		System.out.println(node.toString() + " = " + styles);
	}

	public static void printStackTrace() {
		Exception exception = new Exception();
		exception.printStackTrace();
	}

	/**
	 * Prints information into console about node which is clicked by mouse.
	 *
	 * @param node Parent of the node's tree which handles mouse events.
	 */
	public static void printClickedNode(Node node) {
		if (Parent.class.isAssignableFrom(node.getClass())) {
			Parent parent = (Parent)node;
			for (Node child : parent.getChildrenUnmodifiable()) {
				child.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> printNodeInfo(node));

				printClickedNode(child);
			}
		} else {
			node.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> printNodeInfo(node));
		}
	}

	public static void printCollection(List<?> list) {
		for (int i = 0; i < list.size(); i++) {
			Object o = list.get(i);
			System.out.println("Object at " + i + " position = " + o);
		}
	}

	public static void printNodeInfo(Node node) {
		System.out.println("JavaFX Node Info = " + node.toString());
	}

	public static void dump(Node n) {
		dump(n, 0);
	}
	public static void dump(Node n, int depth) {
		for (int i = 0; i < depth; i++) System.out.print("  ");
		if (n instanceof Parent)
			for (Node c : ((Parent) n).getChildrenUnmodifiable())
				dump(c, depth + 1);
	}
}
