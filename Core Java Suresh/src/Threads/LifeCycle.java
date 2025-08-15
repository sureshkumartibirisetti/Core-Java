package Threads;

public class LifeCycle {
    public static void main(String[] args) throws InterruptedException {
        Runnable r1=()-> System.out.println("hello");
        Thread t1=new Thread(r1,"Th1");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());

    }
}
