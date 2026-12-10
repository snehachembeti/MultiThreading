public class ThreadMethod {
    public static void main(String args[]) throws InterruptedException {
        System.out.println("Main Thread Started");

        // --------- Sleep() ---------
        // The worker sleeps for two seconds while main keeps going.

        Thread sleepThread = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}

            System.out.println("Name : " + Thread.currentThread().getName());
        });

        sleepThread.start();
        System.out.println("Main Thread Ended!");

        // --------- Join() ---------
        // main waits for the worker by calling join() after start().

        Thread joinThread = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}

            System.out.println("Name : " + Thread.currentThread().getName());
        });
        joinThread.start();

        // Wait until the worker finishes.
        joinThread.join();

        // A timed join waits up to one second. Here the worker has already finished.
        joinThread.join(1000);

        System.out.println("Main ends here for join");

        // --------- Yield() ---------
        // After each print, t1 hints that another thread can run. The order can still vary.

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("T1 : " + i);
                Thread.yield();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("T2 : " + i);
            }
        });

        t1.start();
        t2.start();

        // --------- Interrupt() ---------

        Thread interruptThread = new Thread(() -> {
            // Thread.interrupted() checks and clears the current thread's flag.
            // When it returns true, the ! makes the loop stop.
            while (!Thread.interrupted()) {
                System.out.println("Running");
            }
        });
        interruptThread.start();

        // main reads the worker's flag without clearing it.
        System.out.println(interruptThread.isInterrupted());

        // Only main sleeps here. Both checks happen before the interrupt.
        Thread.sleep(1);
        System.out.println(interruptThread.isInterrupted());

        // Ask the worker to stop by setting its interrupt flag.
        interruptThread.interrupt();

        // --------- isAlive() ---------
        // A thread is alive after it starts and until it finishes, even while sleeping.

        Thread aliveThread = new Thread(() -> {
            try
            {
                Thread.sleep(1000);
            }
            catch(Exception e) {}
        });

        // Prints false before the worker starts.
        System.out.println(aliveThread.isAlive());

        aliveThread.start();

        // Usually prints true because the worker is still running or sleeping.
        System.out.println(aliveThread.isAlive());

        // main sleeps for two seconds to give the worker time to finish.
        try
        {
            Thread.sleep(2000);
        }
        catch(Exception e){};

        // Prints false once the worker finishes.
        System.out.println(aliveThread.isAlive());

        // --------- getName() / setName() ---------
        // Print the default name, rename the thread to Worker, then print it again.

        Thread namedThread = new Thread();
        System.out.println(namedThread.getName());
        namedThread.setName("Worker");
        System.out.println(namedThread.getName());

        // --------- getPriority() / setPriority() ---------
        // The thread inherits main's priority. The normal priority is 5.

        Thread priorityThread = new Thread();
        System.out.println(priorityThread.getPriority());

        // 10 is the highest priority. It gives no guarantee about which thread runs first.
        priorityThread.setPriority(10);
        System.out.println(priorityThread.getPriority());

        // --------- setDaemon() ---------
        // The JVM exits when only daemon threads are left, even if they are still working.

        Thread daemonThread = new Thread(() -> {
            while(true)
            {
                System.out.println("Running");
            }
        });

        // Set daemon status before starting the worker.
        daemonThread.setDaemon(true);
        daemonThread.start();

        // Give the worker a brief chance to print before main returns.
        try{
            Thread.sleep(1);
        }
        catch(Exception e) {}
        return;
    }
}
