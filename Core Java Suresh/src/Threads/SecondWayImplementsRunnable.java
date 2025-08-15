package Threads;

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
