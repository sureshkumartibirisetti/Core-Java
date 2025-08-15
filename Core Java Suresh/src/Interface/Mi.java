package Interface;

import java.sql.SQLOutput;

public class Mi implements Laptop{
    @Override
    public void copy() {
        System.out.println("Mi copy");
    }

    @Override
    public void paste() {
        System.out.println("Mi paste");
    }

    @Override
    public void cut() {
        System.out.println("Mi cut");
    }
    public void extraMi(){
        System.out.println("ExtraMi");
    }
}
