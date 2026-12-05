package onl.tesseract.creative;

import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class BukkitScheduledTimerFuture implements ScheduledFuture<Void> {

    private final BukkitTask task;
    private final Instant startTime;
    private final Duration period;

    public BukkitScheduledTimerFuture(BukkitTask task, Instant startTime, Duration period) {
        this.task = task;
        this.startTime = startTime;
        this.period = period;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Duration getPeriod() {
        return period;
    }

    @Override
    public int compareTo(Delayed other) {
        if (other == null) {
            return 1;
        }
        return Long.compare(getDelay(TimeUnit.SECONDS), other.getDelay(TimeUnit.SECONDS));
    }

    @Override
    public long getDelay(TimeUnit unit) {
        long elapsedInPeriod = Math.floorMod(Instant.now().toEpochMilli() - startTime.toEpochMilli(), period.toMillis());
        long remaining = period.toMillis() - elapsedInPeriod;
        return unit.convert(remaining, TimeUnit.MILLISECONDS);
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        task.cancel();
        return true;
    }

    @Override
    public boolean isCancelled() {
        return task.isCancelled();
    }

    @Override
    public boolean isDone() {
        return false;
    }

    @Override
    public Void get() {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public Void get(long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
}
