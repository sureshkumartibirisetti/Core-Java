package InterfaceTask;

public abstract class smartDevice implements Controllable{
    String deviceName;
    String location;
    public smartDevice(String s,String l){
        this.deviceName=s;
        this.location=l;
    }
    public void showDeviceInfo(){
        System.out.println("device Name: "+deviceName);
        System.out.println("Loaction Device : "+location);
    }
    public abstract void performSelfCheck();

}
