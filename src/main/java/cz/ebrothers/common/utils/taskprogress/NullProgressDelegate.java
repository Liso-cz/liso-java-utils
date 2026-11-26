package cz.ebrothers.common.utils.taskprogress;

/**
 * Used instead of NULL value.
 *
 * User: Liso_cz
 * Date: 27.09.2019
 * Time: 19:56
 */
public class NullProgressDelegate implements ProgressDelegate {

    /**
     * Creates a new no-op progress delegate.
     */
    public NullProgressDelegate() {
    }

    @Override
    public void publishMessage(String message) {

    }

    @Override
    public void publishMessage(String pattern, Object... args) {

    }

    @Override
    public void incrementProgress(double step) {

    }

    @Override
    public boolean isCancelRequest() {
        return false;
    }

    @Override
    public void setCancelRequest() {

    }

    @Override
    public void taskStarted() {

    }

    @Override
    public void taskFinished() {

    }
}
