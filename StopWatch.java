public class StopWatch {

    private long startTime;
    private long endTime;

    // No-arg constructor
    public StopWatch() {
        startTime = System.currentTimeMillis();
    }

    // Getter methods
    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    // Start method
    public void start() {
        startTime = System.currentTimeMillis();
    }

    // Stop method
    public void stop() {
        endTime = System.currentTimeMillis();
    }

    // Method to get elapsed time
    public long getElapsedTime() {
        return endTime - startTime;
    }
}
