## There are 4 ways to create the threads
### Java Provides By default only two way to execute threads
1. extends Thread class
2. Implements runnable interface(Functional Interface)
---------
3. Using Anonymous Class Because runnable is function interface is contain only one abstract method
4. Using Lamda Function Because runnable ""
-------------------------------------------------------------------------------------------
# Methods
1. t1.start() - Automatically calls the run method
2. t1.join() - one thread completes then go to next thread
3. t1.sleep(ms) - pause the excetion in the given time
4. t1.getState() - get state of life cycle to use get state
--------------------------------------------------------------------------------------------
# Thread Life Cycle Methods
6 steps

0. New
1. Runnable
2. blocked
3. waiting(join)
4. timed_Waiting(Specific/time)
5. Terminated


--------------------------------------------------------------------------
1. Extends Thread class(By default)
   //Thread ID by default gives JVM doesnt modify
   //Thread name can change through the constructor

    class abc extends Thread{
        public abc(String tname){ // for change thread name
            super(tname);
        }
        @Override
        public void run(){
            System.out.println("abc "+Thread.currentThread().getName()+" >>> "+Thread.currentThread().getId());
        }
    }
    class abc1 extends Thread{
        public abc1(String tname){
         super(tname);
        }
        @Override
        public void run(){
            System.out.println("abc1 "+Thread.currentThread().getName()+" >>> "+Thread.currentThread().getId());
        }
    }
    public class SetThreadName {
        public static void main(String[] args) {
            abc t1=new abc("one");
            abc1 t2=new abc1("two");
            t1.start();
            t2.start();
        }
    }
------------------------------------------------------------------------------------------------------------------
2. Implements Runnable Interface
   //why implements instead of Thread class
   // Extends class can extends only one class in so many places that is problem to code 
   // When using implements interface we can multiple interfaces and extends class also
   class Employee1 implements Runnable{
       @Override
       public void run() {
            System.out.println("Emp1 "+Thread.currentThread().getName()+" >> "+Thread.currentThread().getId());
       }
   }
   class Manager1 implements Runnable{
       @Override
       public void run() {
           System.out.println("Man1 "+Thread.currentThread().getName()+" >> "+Thread.currentThread().getId()); 
       }
   }

    public class SecondWayImplementsRunnable {
        public static void main(String[] args) {
            Employee emp=new Employee();
            Thread t=new Thread(emp,"wow");//thread name change
            t.start();
            Manager man=new Manager();
            Thread t1=new Thread(man,"wow2");//thread name change
            t1.start();
        }
    }
------------------------------------------------------------------------------------------------------
3. Using Anonymous class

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
--------------------------------------------------------------------------------------------------------------------------
4. Using Lamda Expressions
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


