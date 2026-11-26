package cz.ebrothers.common.utils.concurrency;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NumberingThreadFactoryTest {
    @Test
    void numbersThreadsFromOneAndPreservesTheirTask() throws InterruptedException {
        NumberingThreadFactory factory = new NumberingThreadFactory("worker-");
        AtomicBoolean ran = new AtomicBoolean();
        Runnable task = () -> ran.set(true);

        Thread first = factory.newThread(task);
        Thread second = factory.newThread(task);

        assertEquals("worker-1", first.getName());
        assertEquals("worker-2", second.getName());
        first.start();
        first.join();
        assertTrue(ran.get());
    }
}
