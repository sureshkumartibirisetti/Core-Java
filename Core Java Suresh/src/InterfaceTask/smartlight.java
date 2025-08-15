package InterfaceTask;

public class smartlight extends smartDevice {
    public smartlight(String s, String l) {
        super(s, l);
    }
    @Override
    public void performSelfCheck() {
        System.out.println("smartLight class");
    }
    @Override
    public void turnOn() {
        System.out.println("turn On the light");
    }
    @Override
    public void turnOff() {
        System.out.println("turn Off the light");
    }
    @Override
    public void getStatus() {
        System.out.println("getting status");
    }

    public static void main(String[] args) {
        smartlight s=new smartlight("polar","hyderabad");
        s.performSelfCheck();;
        s.turnOff();
        s.turnOn();
        s.getStatus();
    }
}
