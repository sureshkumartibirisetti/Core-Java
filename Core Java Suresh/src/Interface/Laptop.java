package Interface;

public interface Laptop {
    public void copy();
    public void paste();
    public void cut();
    default void security(){
        System.out.println("Security All");
        main1();
    }
    static void audio(){
        main1();
        System.out.println("audio");

    }
    private static void main1(){
        System.out.println("woww private");
    }
}
