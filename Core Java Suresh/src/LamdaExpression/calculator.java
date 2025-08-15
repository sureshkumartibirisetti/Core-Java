package LamdaExpression;

import java.util.Scanner;

interface calInterface{
    void cal(int a,int b,String op);
}

public class calculator {
    public static void main(String[] args) {
        calInterface check=(a,b,op)-> {
            if(op.equals("add")) System.out.println(a+b);
            else if(op.equals("sub")) System.out.println(a-b);
            else if(op.equals("mul")) System.out.println(a*b);
            else if(op.equals("div")) {
                if(b!=0) System.out.println(a/b);
                else System.out.println("Invalid Input");
            }
            else System.out.println("Invalid Input");
        };
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        sc.nextLine();
        String c=sc.nextLine();
        check.cal(a,b,c);

    }
}
