package Inheritance;
interface UserDetails{
    public void UserDetails();
    static void PrintSome(){
        System.out.println("UserDetails Interface");
    }

}
interface AdminDetails{
    public void AdminDet();
    static void AdminDetails(){
        System.out.println("Admin Details");
    }
}
public class multipleInhertance implements UserDetails,AdminDetails {
    @Override
    public void AdminDet() {
        System.out.println("Wow Admin Details are printed");
    }
    @Override
    public void UserDetails() {
        System.out.println("Wow User Details are printed");
    }
    public static void main(String[] args) {
        multipleInhertance mi=new multipleInhertance();
        UserDetails.PrintSome();
        mi.UserDetails();
        System.out.println("---------");
        AdminDetails.AdminDetails();
        mi.AdminDet();
        System.out.println("-----Abstraction-----");
        AdminDetails ad=new multipleInhertance();
        ad.AdminDet();

    }

}
