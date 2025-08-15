package Threads;

public class ThirdWayAnonymousThread {
    public static void main(String[] args) {
        Runnable r1=new Runnable() {
            @Override
            public void run() {
                System.out.println("R1 "+Thread.currentThread().getName()+" > "+Thread.currentThread().getId());
            }
        };
        Runnable r2=new Runnable() {
            @Override
            public void run() {
                System.out.println("R2 "+Thread.currentThread().getName()+" > "+Thread.currentThread().getId());
            }
        };
        Thread t1=new Thread(r1,"t1");//thread name
        Thread t2=new Thread(r2,"t2");//thread name
        t1.start();
        t2.start();
    }
}
