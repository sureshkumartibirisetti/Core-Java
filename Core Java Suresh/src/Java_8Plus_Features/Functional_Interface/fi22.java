package Java_8Plus_Features.Functional_Interface;

public class fi22 {
    public static void main(String[] args) {
        fi2 f=new fi2() {
            @Override
            public void fl() {
                System.out.println("suresh");
            }
        };
        f.fl();
    }
}
