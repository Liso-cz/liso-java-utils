package cz.ebrothers.common.utils.events;

import org.reflections.ReflectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * Takes care about notifying all listeners of certain event. Event type is specified by {@code Interface}
 * passed as argument into {@code invokeEvent} method together with arguments needed for invoking the event handling
 * method of given {@code Interface}. All listeners implementing given {@code Interface} are notified.
 * </p>
 * <p>
 * NOTE: All {@code Interfaces} defining events are FunctionalInterface, In other words, have only one method!
 * </p>
 * <p>
 * This concept is used only for notification of UI about changes taken in application core (business layer). Not otherwise,
 * not for UI only events. It can be easily misused!
 * </p>
 * Example:
 *
 * <pre>{@code public interface ChangeListener {
 *     void handleEvent(String value1, int value2);
 * }
 *
 * public class ListenerClass implements ChangeListener {
 *     @Override
 *     public void handleEvent(String value1, int value2) {
 *         ...event handling code here...
 *     }
 * }
 *
 * EventsService service = new EventsService();
 *
 * ListenerClass listener1 = new ListenerClass();
 * service.registerEventHandler(listener11);
 *
 * service.registerEventHandler(new ChangeListener() {
 *     @Override
 *     public void handleEvent(String value1, int value2) {
 *         ...event handling code here...
 *     }
 * });
 *
 * service.invokeEvent(ChangeListener.class, "Top", 100);
 * }</pre>
 *
 * User: Liso_cz
 * Date: 13.09.2018
 * Time: 1:42
 */
public class EventsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EventsService.class);

    private final List<Object> listeners;

    /**
     * Creates a new event service with an empty list of listeners.
     */
    public EventsService() {
        this.listeners = new ArrayList<>();
    }

    /**
     * Registers listener - registers target object where event will be invoked.
     *
     * @param listener the listener object to register
     */
    public void registerEventHandler(Object listener) {
        listeners.add(listener);
    }
    /**
     * Unregisters listener - unregisters target object from listeners list.
     *
     * @param listener the listener object to unregister
     */
    public void unregisterEventHandler(Object listener) {
        listeners.remove(listener);
    }
    /**
     * Removes all listeners.
     */
    public void clear() {
        listeners.clear();
    }

    /**
     * Invokes given type of the event on all listeners implementing such {@code Interface}. All arguments {@code args}
     * are passed into event handler method of given {@code Interface} in the same order.
     *
     * @param eventInterface Event type defined by given Interface.
     * @param args Event type arguments.
     */
    public void invokeEvent(Class<?> eventInterface, Object... args) {
        for (Object listener : listeners) {
            boolean isHandler = eventInterface.isAssignableFrom(listener.getClass());
            if (isHandler) {
                Method method = findCorrectMethod(eventInterface, args);

                if (method != null) {
                    try {
                        method.invoke(listener, args);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException("Unhandled exception in the event handler!!!", e);
                    }
                } else {
                    throw new IllegalArgumentException(String.format("No corresponding method found in class %s and " +
                            "arguments %s" + "!!!", eventInterface.getClass(), Arrays.toString(args)));
                }
            }
        }
    }

    private Method findCorrectMethod(Class<?> eventInterface, Object... args) {
        Set<Method> allMethods = ReflectionUtils.getAllMethods(eventInterface);
        for (Method method : allMethods) {
            if (method.getParameterCount() == args.length) {
                return method;
            }
        }

        return null;
    }
}
