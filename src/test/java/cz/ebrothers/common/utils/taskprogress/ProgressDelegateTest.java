package cz.ebrothers.common.utils.taskprogress;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class ProgressDelegateTest {
    @Test
    void exposesCallbacksThroughItsInterface() {
        ProgressDelegate delegate = new NullProgressDelegate();
        delegate.publishMessage("started");
        delegate.publishMessage("step {}", 1);
        delegate.incrementProgress(0.25);
        delegate.taskStarted();
        delegate.taskFinished();
        delegate.setCancelRequest();

        assertFalse(delegate.isCancelRequest());
    }
}
