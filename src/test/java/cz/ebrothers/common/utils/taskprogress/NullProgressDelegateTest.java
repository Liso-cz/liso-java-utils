package cz.ebrothers.common.utils.taskprogress;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class NullProgressDelegateTest {
    @Test
    void acceptsProgressCallbacksAndNeverRequestsCancellation() {
        NullProgressDelegate delegate = new NullProgressDelegate();
        delegate.publishMessage("message");
        delegate.publishMessage("value: {}", 1);
        delegate.incrementProgress(0.5);
        delegate.setCancelRequest();
        delegate.taskStarted();
        delegate.taskFinished();

        assertFalse(delegate.isCancelRequest());
    }
}
