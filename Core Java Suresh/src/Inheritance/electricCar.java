package Inheritance;

class vehicle{
    String brand;
    String model;
    int pricePerDay;
    public vehicle(String b,String m,int p){
        this.brand=b;
        this.model=m;
        this.pricePerDay=p;
    }
    public void displayDetails(){
        System.out.println("brand: "+brand);
        System.out.println("model: "+model);
        System.out.println("priceperDay: "+pricePerDay);
    }
}
class car extends vehicle{
    int seatingCapacity;

    public car(String b, String m, int p,int s) {
        super(b, m, p);
        this.seatingCapacity=s;
    }
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("seating capacity: "+seatingCapacity);
    }
}
public class electricCar extends car {
    int batterycapacity;
    public electricCar(String b, String m, int p, int s,int b1) {
        super(b, m, p, s);
        this.batterycapacity=b1;
    }
    public void charge(){
        System.out.println("charging");
    }
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("batteryCapacity: "+batterycapacity);
    }

    public static void main(String[] args) {
        electricCar obj=new electricCar("BMW","xd100",20000,4,2000);
        car obj2=new car("Ferrai","xd100",20000,4);
        vehicle obj3=new vehicle("lambhorghini","xd100",20000);
        obj.displayDetails();
        System.out.println("-------------------");
        obj2.displayDetails();
        System.out.println("-------------------");
        obj3.displayDetails();
    }
}
