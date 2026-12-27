
class Print {

    // Normal display method
    void display(String msg) {
        System.out.println("Start: " +
                           Thread.currentThread().getName());

        System.out.println(msg);

        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("End: " +
                           Thread.currentThread().getName());
    }

    // Synchronized display method
    synchronized void synchronizedDisplay(String msg) {
        System.out.println("Start: " +
                           Thread.currentThread().getName());

        System.out.println(msg);

        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("End: " +
                           Thread.currentThread().getName());
    }
}

class A implements Runnable {

    Print p;
    boolean sync;

    A(Print p, boolean sync) {
        this.p = p;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            p.synchronizedDisplay("Hello from thread");
        else
            p.display("Hello from thread");
    }
}

public class Main {

    public static void main(String[] args) {

        Print p = new Print();

        System.out.println("Without Synchronization:");

        Thread t1 = new Thread(new A(p, false), "Thread-1");
        Thread t2 = new Thread(new A(p, false), "Thread-2");
        Thread t3 = new Thread(new A(p, false), "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWith Synchronization:");

        Thread t4 = new Thread(new A(p, true), "Thread-4");
        Thread t5 = new Thread(new A(p, true), "Thread-5");
        Thread t6 = new Thread(new A(p, true), "Thread-6");

        t4.start();
        t5.start();
        t6.start();
    }
}
