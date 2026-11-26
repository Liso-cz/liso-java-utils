package cz.ebrothers.common.utils.javafx;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.junit.jupiter.api.Test;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FxUtilsTest {
    @Test
    void traversesNodeTreeAndFindsNearestParent() {
        Group root = new Group();
        Group nested = new Group();
        Rectangle leaf = new Rectangle();
        root.getChildren().add(nested);
        nested.getChildren().add(leaf);

        assertSame(nested, FxUtils.findParent(leaf, Group.class));
        List<Node> children = new ArrayList<>();
        FxUtils.visitChildrenTree(root, children::add);
        assertEquals(List.of(nested, leaf), children);

        List<Node> parents = new ArrayList<>();
        FxUtils.visitAllParents(leaf, parents::add);
        assertEquals(List.of(nested, root), parents);
    }

    @Test
    void updatesClassesStylesheetsAndColorValues() throws Exception {
        Group node = new Group();
        node.getStyleClass().add("inactive");
        FxUtils.switchClasses(node, true, "active", "inactive");
        assertTrue(node.getStyleClass().contains("active"));
        assertFalse(node.getStyleClass().contains("inactive"));

        node.getStyleClass().addAll("one", "other");
        FxUtils.switchCssClasses(node, 1, new String[]{"one", "two"});
        assertTrue(node.getStyleClass().contains("two"));
        assertFalse(node.getStyleClass().contains("one"));
        assertTrue(node.getStyleClass().contains("other"));

        URL css = new URL("file:/tmp/test.css");
        FxUtils.loadCssFile(node, css);
        FxUtils.loadCssFile(node, css);
        assertEquals(1, node.getStylesheets().size());
        assertEquals("#FF0000", FxUtils.toRGBCode(Color.RED));
        assertTrue(FxUtils.allColors().contains(Color.RED));
    }
}
