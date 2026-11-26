package cz.ebrothers.common.utils.concurrency;

import java.util.concurrent.ThreadFactory;

/**
 * <p>
 * Create new thread and appends number to the end of its name.
 * </p>
 * <p>
 * Numbering starts from 1
 * </p>
 *
 * User: Liso_cz
 * Date: 07.07.2020
 * Time: 21:37
 */
public class NumberingThreadFactory implements ThreadFactory {

    private int counter;

    private String threadBaseName;

    /**
     * Creates a new thread factory that names threads starting from 1, based on the given base name.
     *
     * @param threadBaseName the base name for created threads
     */
    public NumberingThreadFactory(String threadBaseName) {
        this.counter = 0;
        this.threadBaseName = threadBaseName;
    }

    /**
     * Creates a new thread and appends a number to the end of its name.
     *
     * @param task the task the new thread will run
     * @return the newly created thread
     */
    @Override
    public Thread newThread(Runnable task) {
        counter++;

        String threadName = threadBaseName + counter;
        Thread thread = new Thread(task, threadName);
        return thread;
    }
}
