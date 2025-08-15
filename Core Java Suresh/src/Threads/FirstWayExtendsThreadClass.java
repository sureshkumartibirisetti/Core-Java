package Threads;
//Thread ID by default gives JVM doesnt modify
//Thread name can change through the constructor

class abc extends Thread{
    public abc(String tname){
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
public class FirstWayExtendsThreadClass {
    public static void main(String[] args) {
        abc t1=new abc("one");
        abc1 t2=new abc1("two");
        t1.start();
        t2.start();

    }
}
