* problems with the multithreading(data can loss to overcome that problem to use synchronized)
* what is race condition
* what is synchronization 
* what is synchronized keyword? why we should it? how we should use it?
* Import points to remember
----------------------------------
two keyword to overcome the race condition
* volatile (to get the data)
* Synchronized(to increment the data we use synchronized keyword)

# Synchronized
* can use in method or inside the method specific part
  ex:- public synchronized void incrementBrick(){}
               or
  ex:-public void incrementBrick(){  // public synchronized void incrementBrick(){}
          BrickCount+=50;
          synchronized (this){
              BrickCount2+=50;
          }
      }
# Volatile

---------------------------------------------------------------------------------
# race Condition
/* race condition Nothing two or more threads at a time incrementing one value 
that confused that may be or may not be right then it is called race codition
*/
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
        for(int i=0;i<10000;i+=50){
            bd.incrementBrick();
        }
    };
    Runnable r3=()->{
        for(int i=0;i<10000;i+=50){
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

    }
}
class BrickDiary{
    int BrickCount=0;
    public void incrementBrick(){
        BrickCount+=50;
    }
}