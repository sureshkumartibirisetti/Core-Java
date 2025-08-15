package Threads;
//Race Condition

public class SynchronizedThread {
    public static void main(String[] args) throws InterruptedException {
        BrickDiary bd=new BrickDiary();
        Runnable r1=()->{
            for(int i=0;i<10000;i+=50){
                bd.incrementBrick();
            }
        };
        Runnable r2=()->{
            for(int i=0;i<15000;i+=50){
                bd.incrementBrick();
            }
        };
        Runnable r3=()->{
            for(int i=0;i<5000;i+=50){
                bd.incrementBrick();
            }
        };
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);
        Thread t3=new Thread(r3);
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println(bd.BrickCount);
        System.out.println(bd.BrickCount2);

    }
}
class BrickDiary{
    int BrickCount=0;
    int BrickCount2=0;
    public void incrementBrick(){  // public synchronized void incrementBrick(){}
        BrickCount+=50;
        synchronized (this){
            BrickCount2+=50;
        }
    }
}
