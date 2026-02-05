import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

class TelecomResource {
    private final ReentrantLock lock = new ReentrantLock();

    public boolean acquireResources(TelecomResource other) throws InterruptedException {
        // Use tryLock to prevent permanent deadlock
        if (this.lock.tryLock(500, TimeUnit.MILLISECONDS)) {
            try {
                if (other.lock.tryLock(500, TimeUnit.MILLISECONDS)) {
                    try { return true; } // Success
                    finally { other.lock.unlock(); }
                }
            } finally { this.lock.unlock(); }
        }
        return false; // Fail and retry
    }
}