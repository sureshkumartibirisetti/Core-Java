package ExceptionHandling;

public class problem {
    public static void main(String[] args) {
        String str="Hi How Are You";
        int a=0;
        int temp=1;
        for(int i=0;i<str.length();i++){

           if(str.charAt(i)==' '){
               System.out.println(str.charAt(i+1)+" at index no: "+(i+1));
           }
        }
    }
}
