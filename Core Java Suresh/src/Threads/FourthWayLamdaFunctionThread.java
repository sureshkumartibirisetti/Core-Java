package Threads;

public class FourthWayLamdaFunctionThread {
    public static void main(String[] args) throws InterruptedException {
        Runnable r1=()-> {
            for(int i=0;i<100;i++) {
                System.out.println("R1 " + Thread.currentThread().getName() + " > " + Thread.currentThread().getId());
            }
        };
        Runnable r2=()-> {
            for(int i=0;i<5;i++) {
                System.out.println("R2 " + Thread.currentThread().getName() + " > " + Thread.currentThread().getId());
            }
        };
        Thread t1=new Thread(r1,"Th1");
        Thread t2=new Thread(r2,"Th2");
        t1.start();
        t1.sleep(10000);//provides milli seconds (sec*1000) pause the execution
        //t1.join();// If thread t1 completes then go to next thread t2
        t2.start();
    }
}
