/*Create a java application where we have one Mobile Manufacturing Company, they will design a respective branded mobile with
 specifications like RAM, ROM, OS Name, OS Version, Camera, Processor, Battery, Display Type, and price then, this mobile will
  be released into the wholesale market then the price has to increase by some percentage, from here it will be released into
   the retail market again price has to increase by some percentage then from here this mobile will be purchased by the customer,
    customer has to display all these values with updated price with respect to one user-defined method and then invoke display method under the main method*/


    class MFG
    {
        static java.util.Scanner sc=new java.util.Scanner(System.in);
        String RAM =sc.next();
        String ROM =sc.next();
        String OS_NAME=sc.next();
        String OS_VERSION=sc.next();
        String camera=sc.next();
        String processor=sc.next();
        int battery=sc.nextInt();
        String display=sc.next();
        double price=sc.nextDouble();
    }
    class WS extends MFG
    {
        Double WSP=price+(price*10/100);
    }
    class RM extends WS
    {
        Double RMP=WSP+(WSP*5/100);
    }
    class cus extends RM 
    {
       void display()
       {
         System.out.println(RAM);
          System.out.println(ROM);
           System.out.println(OS_NAME);
            System.out.println(OS_VERSION);
             System.out.println(camera);
              System.out.println(processor);
               System.out.println(battery);
                System.out.println(display);
                 System.out.println(price);
            System.out.println(WSP);
            System.out.println(RMP);

       }
    }
    class user 
    {
       public static void main(String[]args)
       {
        cus obj=new cus();
        obj.display();
       }
    }
       
   
