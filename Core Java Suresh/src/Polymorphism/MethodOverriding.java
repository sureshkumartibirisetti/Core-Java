package Polymorphism;

/**
 * Runtime ploymorphism means program can acheived at run time can avheieved by method overriding then it is called run time ploymorphism
 */
class Methods{
    public void add(){
        System.out.println("adding functionality");
    }
}

public class MethodOverriding extends Methods{
    @Override
    public void add(){
        System.out.println("adding functionality in sub class");
    }

    public static void main(String[] args) {
        MethodOverriding mo=new MethodOverriding();
        mo.add();

    }
}
