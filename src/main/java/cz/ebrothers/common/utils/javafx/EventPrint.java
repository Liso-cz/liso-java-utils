package cz.ebrothers.common.utils;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;

/**
 * User: Jan Fryblík Date: 2/12/15 Time: 9:25 AM
 */
public class EventPrint
{
	private static EventHandler<MouseEvent> mouseHandler = new EventHandler<MouseEvent>() {

		@Override
		public void handle(MouseEvent mouseEvent) {
			System.out.println(mouseEvent.getEventType() + "\n"
									   + "X : Y - " + mouseEvent.getX() + " : " + mouseEvent.getY() + "\n"
									   + "SceneX : SceneY - " + mouseEvent.getSceneX() + " : " + mouseEvent.getSceneY() + "\n"
									   + "ScreenX : ScreenY - " + mouseEvent.getScreenX() + " : " + mouseEvent.getScreenY());


		}

	};
	private static EventHandler<DragEvent> dragHandler = new EventHandler<DragEvent>()
	{
		@Override
		public void handle(DragEvent mouseEvent) {
			System.out.println(mouseEvent.getEventType() + "\n"
									   + "X : Y - " + mouseEvent.getX() + " : " + mouseEvent.getY() + "\n"
									   + "SceneX : SceneY - " + mouseEvent.getSceneX() + " : " + mouseEvent.getSceneY() + "\n"
									   + "ScreenX : ScreenY - " + mouseEvent.getScreenX() + " : " + mouseEvent.getScreenY());
		}
	};

	public static void bindAllEvents(Node node) {
//		node.addEventFilter(MouseEvent.MOUSE_PRESSED, mouseHandler);
//		node.addEventFilter(MouseEvent.MOUSE_RELEASED, mouseHandler);
//		node.addEventFilter(MouseEvent.MOUSE_MOVED, mouseHandler);
//		node.addEventFilter(MouseEvent.MOUSE_ENTERED, mouseHandler);
//		node.addEventFilter(MouseEvent.MOUSE_EXITED, mouseHandler);

		node.addEventFilter(MouseEvent.DRAG_DETECTED, mouseHandler);
		node.addEventFilter(DragEvent.DRAG_DROPPED, dragHandler);
		node.addEventFilter(DragEvent.DRAG_DONE, dragHandler);
		node.addEventFilter(DragEvent.DRAG_OVER, dragHandler);
		node.addEventFilter(DragEvent.DRAG_ENTERED, dragHandler);
		node.addEventFilter(DragEvent.DRAG_EXITED, dragHandler);

//		node.setOnMousePressed(x -> System.out.println(node.getClass().getSimpleName() + "mouse pressed"));
//		node.setOnMouseReleased(x -> System.out.println(node.getClass().getSimpleName() + "mouse released"));
//		node.setOnMouseMoved(x -> System.out.println(node.getClass().getSimpleName() + "mouse moved"));
//
//		node.setOnDragDetected(x -> System.out.println(node.getClass().getSimpleName() + "drag detected"));
//		node.setOnDragOver(x -> System.out.println(node.getClass().getSimpleName() + "drag over"));
//		node.setOnDragDropped(x -> System.out.println(node.getClass().getSimpleName() + "drag dropped"));
//		node.setOnDragDone(x -> System.out.println(node.getClass().getSimpleName() + "drag done"));
//		node.setOnDragEntered(x -> System.out.println(node.getClass().getSimpleName() + "drag entered"));
//		node.setOnDragExited(x -> System.out.println(node.getClass().getSimpleName() + "drag exited"));
//
//		node.setOnMouseDragEntered(x -> System.out.println(node.getClass().getSimpleName() + "mouse drag entered"));
//		node.setOnMouseDragExited(x -> System.out.println(node.getClass().getSimpleName() + "mouse drag exited"));
//		node.setOnMouseDragOver(x -> System.out.println(node.getClass().getSimpleName() + "mouse drag over"));
//		node.setOnMouseDragged(x -> System.out.println(node.getClass().getSimpleName() + "mouse drag dragged"));
//		node.setOnMouseDragReleased(x -> System.out.println(node.getClass().getSimpleName() + "mouse drag released"));
	}
}
