package cz.ebrothers.common.utils.concurrent;

import java.util.concurrent.ThreadFactory;

/**
 * <p>
 * Create new thread and appends number to the end of its name.
 * </p>
 * <p>
 * Numbering starts from 1
 * </p>
 *
 * User: Jan Fryblík
 * Date: 07.07.2020
 * Time: 21:37
 */
public class NumberingThreadFactory implements ThreadFactory {

    private int counter;

    private String threadBaseName;

    public NumberingThreadFactory(String threadBaseName) {
        this.counter = 0;
        this.threadBaseName = threadBaseName;
    }

    @Override
    public Thread newThread(Runnable task) {
        counter++;

        String threadName = threadBaseName + counter;
        Thread thread = new Thread(task, threadName);
        return thread;
    }
}
