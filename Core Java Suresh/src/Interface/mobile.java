package Interface;

public interface mobile {
    public void screen();
    public void power();
    public void os();
    default void Info(){
        System.out.println("all mobile are available");
    }
    public void separateOs();
}
