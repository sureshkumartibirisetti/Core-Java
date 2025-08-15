package Threads;

class Employee extends Thread{
    @Override
    public void run(){
        System.out.println("Employee "+Thread.currentThread().getName()+" >>> "+Thread.currentThread().getId());
    }
}
class Manager extends Thread{
    @Override
    public void run(){
        System.out.println("manager "+Thread.currentThread().getName()+" >>> "+Thread.currentThread().getId());

    }
}

public class MultiThread {
    public static void main(String[] args) {
        Employee emp=new Employee();
        emp.start();
        Manager man=new Manager();
        man.start();

        Thread t1=new Thread();
        Thread t2=new Thread();
        Thread t3=new Thread();
        Thread t4=new Thread();
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        System.out.println(Thread.activeCount());
    }
}
