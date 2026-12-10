// Q9: Synchronized counter shared by a Thread subclass and a Runnable
class Counter {
    int count = 0;

    void increment() {
        synchronized (this) {       // only one thread at a time
            count++;
        }
    }
}

class WorkerThread extends Thread {
    Counter c;
    WorkerThread(Counter c) { this.c = c; }

    public void run() {
        for (int i = 0; i < 1000; i++) c.increment();
    }
}

class WorkerRunnable implements Runnable {
    Counter c;
    WorkerRunnable(Counter c) { this.c = c; }

    public void run() {
        for (int i = 0; i < 1000; i++) c.increment();
    }
}

public class Q9 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        WorkerThread t1 = new WorkerThread(counter);
        Thread t2 = new Thread(new WorkerRunnable(counter));

        t1.setPriority(Thread.MAX_PRIORITY);    // 10
        t2.setPriority(Thread.MIN_PRIORITY);    // 1

        System.out.println("Before start: t1 alive = " + t1.isAlive() + ", t2 alive = " + t2.isAlive());

        t1.start();
        t2.start();

        System.out.println("After start:  t1 alive = " + t1.isAlive() + ", t2 alive = " + t2.isAlive());

        t1.join();      // wait for both threads to finish
        t2.join();

        System.out.println("After finish: t1 alive = " + t1.isAlive() + ", t2 alive = " + t2.isAlive());
        System.out.println("Final count = " + counter.count);   // 2000
    }
}
