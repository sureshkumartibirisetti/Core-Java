/* create a java application where we have one class insta it contains two private varible like user name and password intialise
 these variables using constaructor and provide respective setter and getter methods we have a seperate class like user under the 
 main method of these class create an account for class insta and now try to login vth the account by takung two additional variables
  for usrname and password and compare them vth variablees of insta class id the both the details match print login successful else
   print login failed.*/

   import java.util.Scanner;
   class Insta{
        Scanner sc=new Scanner(System.in);
            private String username;
            private String password;
            Insta(String username,String password)
            {
                this.username=username;
                this.password=password;
            }
            String get()
            {
                return username;
            }
            String get1(){
                return password;
            }
   }
   class user{
    static java.util.Scanner sc=new java.util.Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("main");
        Insta acc=new Insta(sc.next(),sc.next());
        System.out.println("user inputs");
        String username1=sc.next();
        String password1=sc.next();
        if(username1.equals(acc.get()) && password1.equals(acc.get1()))
        {
            System.out.println("login succsesful");
        }
        else{
            System.out.println("login failed");
        }
    }
   }