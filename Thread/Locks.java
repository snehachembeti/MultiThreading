public class Locks {
    public static void main(String args[]) throws InterruptedException {
        // --------- Synchronized Block ---------
        // Both workers lock the same counter before updating it.

        Counter2 sharedCounter = new Counter2();
        Thread firstWorker = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                sharedCounter.increment();
            }
        });

        Thread secondWorker = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                sharedCounter.increment();
            }
        });

        firstWorker.start();
        secondWorker.start();

        // Wait for both workers before reading the count.
        firstWorker.join();
        secondWorker.join();
        System.out.println(sharedCounter.count);

        // --------- Synchronized Method ---------
        // Each call to show() holds the same Test object's lock for both prints.

        Test test = new Test();
        Thread firstShowThread = new Thread(() -> {
            test.show();
        });
        Thread secondShowThread = new Thread(() -> {
            test.show();
        });
        firstShowThread.start();
        secondShowThread.start();

        // --------- Different Methods, Separate Locks ---------
        // deposit() uses ob1. withdraw() uses the Bank lock and ob2, so the calls can overlap.

        Bank bank = new Bank();
        Thread depositThread = new Thread(() -> {
            bank.deposit();
        });
        Thread withdrawThread = new Thread(() -> {
            bank.withdraw();
        });

        depositThread.start();
        withdrawThread.start();

        // --------- Static Synchronized Method ---------
        // Both workers increment the same static count using the Random.class lock.

        Thread t1 = new Thread(() -> {Random.increament();});
        Thread t2 = new Thread(() -> {Random.increament();});

        // main prints after each start() without waiting for the worker to finish.
        // The values can vary depending on when the workers run.
        t1.start();
        System.out.println(Random.count);
        t2.start();
        System.out.println(Random.count);
    }
}

class Counter2 {
    int count;

    // Only the code inside this block holds the counter's lock.
    void increment() {
        synchronized (this) {
            count++;
        }
    }
}

class Test {
    // A synchronized instance method holds this object's lock until it returns.
    synchronized void show() {
        System.out.println(Thread.currentThread().getName() + " " + "Inside Show");
        // The lock is still held here, even though the message says Outside Show.
        System.out.println(Thread.currentThread().getName() + " " + "Outside Show");
    }
}

class Bank {
    Object ob1 = new Object();
    Object ob2 = new Object();

    void deposit() {
        // This block holds ob1's lock, including while the thread sleeps.
        synchronized (ob1) {
            System.out.println("Deposit");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {}
        }
    }

    // synchronized on the method takes the Bank object's lock.
    synchronized void withdraw() {
        // This block also takes ob2's lock while the Bank lock is still held.
        synchronized (ob2) {
            System.out.println("Withdraw");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {}
        }
    }
}

class Random{

    static int count = 1;

    // Only one thread at a time can increment count under the class lock.
    synchronized static void increament()
    {
        count++;
    }
}
