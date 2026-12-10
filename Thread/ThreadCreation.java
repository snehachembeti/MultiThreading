public class ThreadCreation {
    public static void main(String args[]) {
        System.out.println(Thread.currentThread().getName());

        // Give a thread a job from a Runnable class.
        Runnable myRunnable = new myRunnable();
        Thread t1 = new Thread(myRunnable);
        t1.start();
        System.out.println(t1.getName());

        // Write the Runnable job inline with a lambda.
        Thread t2 = new Thread(() -> System.out.println("Lamba Runnable"));
        t2.start();
        System.out.println(t2.getName());

        // myThread extends Thread and defines its job in run().
        Thread t3 = new myThread();
        t3.start();
        System.out.println(t3.getName());
        // System.out.println(t3.getId());


        // Compare the states of t4 and main.
        Thread mainThread = Thread.currentThread();
        Thread t4 = new Thread(() -> {
            System.out.println("Current Thread State " + Thread.currentThread().getState());
            System.out.println("Main Thread State " + mainThread.getState());
        });

        System.out.println(t4.getState()); // main sees NEW before start().
        t4.start(); // main and t4 can now print in either order.
        // for (int i = 0; i < 100; i++) System.out.println(t4.getState());

        try {
            // Only main sleeps. t4 can keep running.
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        System.out.println(t4.getState()); // TERMINATED if t4 has finished.
    }
}

class myRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable is running");
    }
}

class myThread extends Thread {
    @Override
    public void run() {
        System.out.println("Your Thread is running");
    }
}
