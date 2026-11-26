package cz.ebrothers.common.utils.taskprogress;

/**
 * Via this object we can do callbacks into UI again and control progress bar and progress messages. Also we can send
 * cancel request down into task. Which means, every cancelable task should be regularly
 * call {@code isCancelRequest} method.
 *
 * User: Liso_cz
 * Date: 27.09.2019
 * Time: 15:42
 */
public interface ProgressDelegate {

    /**
     * <p>
     * Displays progress message.
     * </p>
     * NOTE: call this method in background thread.
     *
     * @param message the progress message to display
     */
    void publishMessage(String message);
    /**
     * Displays a formatted progress message.
     *
     * @param pattern the message pattern
     * @param args    the arguments for the pattern
     */
    void publishMessage(String pattern, Object... args);

    /**
     * <p>
     * Adds given {@code step} value to current progress bar state. In other works,
     * current progress status will be incremented by {@code step} value.
     * </p>
     * NOTE: call this method in background thread.
     *
     * @param step Value between 0 and 1.
     */
    void incrementProgress(double step);

    /**
     * Returns {@code true} if cancel of running task is requested by user.
     *
     * @return {@code true} if cancel is requested
     */
    boolean isCancelRequest();

    /**
     * Sets cancel request to {@code true}.
     */
    void setCancelRequest();

    /**
     * <p>
     * Performs UI tasks when background task has started.
     * </p>
     * NOTE: call this method in Java FX thread only.
     *
     */
    void taskStarted();
    /**
     * <p>
     * Performs UI tasks when background task has finished. No matter if it failed or succeeded.
     * </p>
     * NOTE: call this method in Java FX thread only.
     */
    void taskFinished();
}
