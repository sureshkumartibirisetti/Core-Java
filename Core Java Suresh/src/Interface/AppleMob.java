package Interface;

public class AppleMob extends commonFeature{
    @Override
    public void separateOs() {
        System.out.println("ios");
    }
    public void totalApple(){
        power();
        screen();
        os();
        separateOs();
    }
}
