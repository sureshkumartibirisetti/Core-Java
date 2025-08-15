package Interface;

public class MobInfo {
    public static void main(String[] args) {
        AppleMob apple=new AppleMob();
        apple.totalApple();
        apple.Info();
        System.out.println("---------");
        googleMob google=new googleMob();
        google.Info();
        google.power();
        google.os();
        google.separateOs();
    }
}
