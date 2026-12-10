public class Problems {
    static volatile boolean stopRequested = false;
    static boolean dataReady = false;
    static int sharedValue = 0;

    public static void main(String args[]) throws InterruptedException {
        // --------- Race Condition ---------
        // Both threads increment one counter. Updates can overlap and get lost.

        Counter sharedCounter = new Counter();
        Thread firstCounterThread = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                sharedCounter.increment();
            }
        });
        Thread secondCounterThread = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                sharedCounter.increment();
            }
        });

        firstCounterThread.start();
        secondCounterThread.start();

        // Wait for both threads. Without lost updates, the total is 20,000.
        firstCounterThread.join();
        secondCounterThread.join();
        System.out.println(sharedCounter.count);

        // --------- Volatile ---------
        // volatile makes stopRequested changes visible to the waiting thread.

        Thread stopSignalThread = new Thread(() -> {
            try {
                Thread.sleep(1);
            } catch (Exception e) {}

            stopRequested = true;
        });
        Thread waitingThread = new Thread(() -> {
            while (!stopRequested) {
            }
        });

        stopSignalThread.start();
        waitingThread.start();

        // --------- Ordering ---------
        // The writer sets sharedValue first. The reader may run before the writer.

        Thread writerThread = new Thread(() -> {
            sharedValue = 10;
            dataReady = true;
        });
        Thread readerThread = new Thread(() -> {
            // With a plain flag, the reader can see true and still read the old value.
            if (dataReady) {
                System.out.println(sharedValue);
            }
        });

        writerThread.start();
        readerThread.start();
    }
}

class Counter {
    public int count = 0;

    void increment() {
        count++;
    }
}
