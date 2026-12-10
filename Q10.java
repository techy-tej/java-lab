// Q10: Thread states, priorities, and safe suspend/resume/stop

// Part A: three threads that print a count
class MyThread extends Thread {
    MyThread(String name) { super(name); }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
            try { Thread.sleep(200); } catch (InterruptedException e) { }
        }
    }
}

// Part B: a worker that can be suspended, resumed and stopped safely
class Worker extends Thread {
    private volatile boolean running = true;
    private volatile boolean suspended = false;

    public void run() {
        int i = 0;
        while (running) {
            synchronized (this) {
                while (suspended && running) {
                    try { wait(); } catch (InterruptedException e) { }
                }
            }
            if (!running) break;
            System.out.println("Worker working... " + (++i));
            try { Thread.sleep(300); } catch (InterruptedException e) { }
        }
        System.out.println("Worker stopped");
    }

    void mySuspend() { suspended = true; }

    synchronized void myResume() {
        suspended = false;
        notify();
    }

    synchronized void myStop() {
        running = false;
        suspended = false;
        notify();                   // wake up if waiting
    }
}

public class Q10 {
    public static void main(String[] args) throws InterruptedException {
        // ---------- Part A ----------
        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");
        MyThread t3 = new MyThread("Thread-C");
        t1.setPriority(Thread.MIN_PRIORITY);    // 1
        t2.setPriority(Thread.NORM_PRIORITY);   // 5
        t3.setPriority(Thread.MAX_PRIORITY);    // 10

        System.out.println("Before start: " + t1.getState() + ", " + t2.getState() + ", " + t3.getState());
        t1.start(); t2.start(); t3.start();

        Thread.sleep(100);
        System.out.println("While running: " + t1.getState() + ", " + t2.getState() + ", " + t3.getState());

        t1.join(); t2.join(); t3.join();
        System.out.println("After end: " + t1.getState() + ", " + t2.getState() + ", " + t3.getState());

        // ---------- Part B ----------
        System.out.println("\n--- Suspend / Resume / Stop demo ---");
        Worker w = new Worker();
        w.start();
        Thread.sleep(1000);

        System.out.println("Main: suspending worker");
        w.mySuspend();
        Thread.sleep(1000);

        System.out.println("Main: resuming worker");
        w.myResume();
        Thread.sleep(1000);

        System.out.println("Main: stopping worker");
        w.myStop();
        w.join();
        System.out.println("Worker state: " + w.getState());
    }
}
