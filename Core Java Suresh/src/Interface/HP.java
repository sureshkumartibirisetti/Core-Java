package Interface;

public class HP implements Laptop{
    @Override
    public void copy() {
        System.out.println("Hp copy");
    }

    @Override
    public void paste() {
        System.out.println("HP paste");
    }

    @Override
    public void cut() {
        System.out.println("HP cut");
    }
    public void extraHp(){
        System.out.println("Extra HP");
    }
    public void security(){
        System.out.println("Hp security");
    }
}
