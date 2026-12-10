// Q11: Producer-Consumer with a one-value buffer
class Buffer {
    private int value;
    private boolean full = false;

    synchronized void put(int v) throws InterruptedException {
        while (full) wait();            // buffer full -> producer waits
        value = v;
        full = true;
        System.out.println("Produced: " + v);
        notify();                       // wake up consumer
    }

    synchronized int get() throws InterruptedException {
        while (!full) wait();           // buffer empty -> consumer waits
        full = false;
        System.out.println("Consumed: " + value);
        notify();                       // wake up producer
        return value;
    }
}

class Producer extends Thread {
    Buffer b;
    Producer(Buffer b) { this.b = b; }

    public void run() {
        try {
            for (int i = 1; i <= 10; i++) b.put(i);
        } catch (InterruptedException e) { }
    }
}

class Consumer extends Thread {
    Buffer b;
    Consumer(Buffer b) { this.b = b; }

    public void run() {
        try {
            for (int i = 1; i <= 10; i++) b.get();
        } catch (InterruptedException e) { }
    }
}

public class Q11 {
    public static void main(String[] args) throws InterruptedException {
        Buffer b = new Buffer();
        Producer p = new Producer(b);
        Consumer c = new Consumer(b);

        p.start();
        c.start();

        p.join();
        c.join();
        System.out.println("Done");
    }
}
