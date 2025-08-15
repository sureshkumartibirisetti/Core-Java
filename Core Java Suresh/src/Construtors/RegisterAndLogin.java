package Construtors;

public class RegisterAndLogin {
    String userName;
    String password;
    void register(String userName,String password){
        this.userName=userName;
        this.password=password;
    }
    void login(String u,String p){
        if(userName==u && password==p){
            System.out.println("Login Successfully");
        }else{
            System.out.println("Invalid details");
        }
    }
    public static void main(String[] args) {
        RegisterAndLogin obj=new RegisterAndLogin();
        obj.register("suresh","123445678");
        obj.login("suresh","12344567");

    }
}
