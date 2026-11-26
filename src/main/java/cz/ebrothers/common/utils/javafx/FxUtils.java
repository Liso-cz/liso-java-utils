package cz.ebrothers.common.utils.javafx;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;

import java.lang.reflect.Field;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * JavaFX utility helpers for manipulating nodes, stylesheets and CSS classes.
 */
public final class FxUtils {

	private FxUtils() {
	}

	/**
	 * Finds the nearest ancestor of the given child that is an instance of the given parent class.
	 *
	 * @param child      the starting node
	 * @param parentClass the parent class to look for
	 * @param <T>         the type of the parent
	 * @return the closest matching ancestor, or {@code null} if none is found
	 */
	public static <T extends Parent> T findParent(Node child, Class<T> parentClass) {
		Parent parent = child.getParent();
		while (parent != null && parentClass.isAssignableFrom(parent.getClass()) == false) {
			parent = parent.getParent();
		}
		return (T) parent;
	}

	/**
	 * Recursively resizes the given node and all of its children.
	 *
	 * Fixes a drawing issues in early stages of JavaFX.
	 *
	 * @param node the node to resize
	 */
	public static void resizeAll(Node node) {
		node.autosize();
		node.applyCss();

		if (Parent.class.isAssignableFrom(node.getClass())) {
			Parent parent = (Parent) node;

			ObservableList<Node> childrenUnmodifiable = parent.getChildrenUnmodifiable();
			for (Node child : childrenUnmodifiable) {
				resizeAll(child);
			}

			parent.layout();
			parent.requestLayout();
		}
	}

	/**
	 * Applies CSS, autosizes and lays out the given node, including its parent if applicable.
	 *
	 * @param node the node to apply
	 */
	public static void apply(Node node) {
		node.applyCss();
		node.autosize();

		if (node instanceof Parent) {
			Parent parent = (Parent) node;
			parent.requestLayout();
			parent.layout();
		}
	}

	/**
	 * Switches the CSS class of a node based on a boolean flag.
	 *
	 * @param node             the node whose style class is changed
	 * @param activated        {@code true} to activate, {@code false} to deactivate
	 * @param activeClassName  the CSS class added when activated
	 * @param inactiveClassName the CSS class added when deactivated
	 */
	public static void switchClasses(Node node, boolean activated, String activeClassName, String inactiveClassName) {
		if (activated) {
			node.getStyleClass().remove(inactiveClassName);
			node.getStyleClass().add(activeClassName);
		} else {
			node.getStyleClass().remove(activeClassName);
			node.getStyleClass().add(inactiveClassName);
		}
	}

	/**
	 * Switches CSS classes so that only the class at the given index is kept, all others are removed.
	 *
	 * @param node      the node whose style class is changed
	 * @param activeIndex the index of the class to keep
	 * @param classes   the array of CSS classes
	 */
	public static void switchCssClasses(Node node, int activeIndex, String[] classes) {
		ObservableList<String> nodeCssClasses = node.getStyleClass();
		nodeCssClasses.removeAll(classes);
		nodeCssClasses.add(classes[activeIndex]);
	}

	/**
	 * Loads a CSS file for a Parent component from a classpath resource path.
	 *
	 * @param parent  the parent component
	 * @param filePath the path to the CSS file
	 */
	public static void loadCssFile(Parent parent, String filePath) {
		URL cssFileUrl = parent.getClass().getResource(filePath);
		loadCssFile(parent, cssFileUrl);
	}

	/**
	 * Loads a CSS file for a Parent component from a URL.
	 *
	 * @param parent     the parent component
	 * @param cssFileUrl the URL of the CSS file
	 */
	public static void loadCssFile(Parent parent, URL cssFileUrl) {
		String externalFilePath = cssFileUrl.toExternalForm();

		ObservableList<String> stylesheets = parent.getStylesheets();
		if (!stylesheets.contains(externalFilePath)) {
			stylesheets.add(externalFilePath);
		}
	}

	/**
	 * Loads a CSS file for a Scene component from a URL.
	 *
	 * @param parent     the scene component
	 * @param cssFileUrl the URL of the CSS file
	 */
	public static void loadCssFile(Scene parent, URL cssFileUrl) {
		String externalFilePath = cssFileUrl.toExternalForm();

		ObservableList<String> stylesheets = parent.getStylesheets();
		if (!stylesheets.contains(externalFilePath)) {
			stylesheets.add(externalFilePath);
		}
	}

	/**
	 * Converts a color to its RGB hexadecimal code.
	 *
	 * @param color the color to convert
	 * @return the RGB code string, e.g. {@code "#FF0000"}
	 */
	public static String toRGBCode(Color color) {
		return String.format("#%02X%02X%02X",
				(int) (color.getRed() * 255),
				(int) (color.getGreen() * 255),
				(int) (color.getBlue() * 255));
	}

	/**
	 * Collects all predefined {@link Color} constants using reflection.
	 *
	 * @return a list of all {@link Color} constants
	 * @throws ClassNotFoundException if the Color class cannot be found
	 * @throws IllegalAccessException if the Color fields cannot be accessed
	 */
	public static List<Color> allColors() throws ClassNotFoundException, IllegalAccessException {
		List<Color> colors = new ArrayList<>();
		Class<?> clazz = Class.forName("javafx.scene.paint.Color");
		if (clazz != null) {
			Field[] fields = clazz.getFields();
			for (int i = 0; i < fields.length; i++) {
				Field f = fields[i];
				Object obj = f.get(null);
				if (obj instanceof Color) {
					colors.add((Color) obj);
				}
			}
		}
		return colors;
	}

	/**
	 * Visits all children of the given node tree, invoking the consumer for each child.
	 *
	 * @param node    the root node of the tree
	 * @param consumer the action performed on each child node
	 */
	public static void visitChildrenTree(Node node, Consumer<Node> consumer) {
		if (node instanceof Parent) {
			Parent parent = (Parent) node;

			for (Node child : parent.getChildrenUnmodifiable()) {
				consumer.accept(child);

				visitChildrenTree(child, consumer);
			}
		}
	}

	/**
	 * Visits all parents of the given node, walking up the node tree.
	 *
	 * @param node    the starting node
	 * @param consumer the action performed on each parent node
	 */
	public static void visitAllParents(Node node, Consumer<Parent> consumer) {
		Parent parent = node.getParent();
		while (parent != null) {
			consumer.accept(parent);

			parent = parent.getParent();
		}
	}
}
