package cz.ebrothers.common.utils.events;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventsServiceTest {
    public interface StringEvent {
        void changed(String value);
    }

    @Test
    void invokesRegisteredListenersAndSupportsUnregisterAndClear() {
        EventsService service = new EventsService();
        List<String> received = new ArrayList<>();
        StringEvent first = received::add;
        StringEvent second = value -> received.add("second:" + value);
        service.registerEventHandler(first);
        service.registerEventHandler(second);

        service.invokeEvent(StringEvent.class, "initial");
        assertEquals(List.of("initial", "second:initial"), received);

        service.unregisterEventHandler(first);
        service.invokeEvent(StringEvent.class, "remaining");
        service.clear();
        service.invokeEvent(StringEvent.class, "ignored");
        assertEquals(List.of("initial", "second:initial", "second:remaining"), received);
    }
}
