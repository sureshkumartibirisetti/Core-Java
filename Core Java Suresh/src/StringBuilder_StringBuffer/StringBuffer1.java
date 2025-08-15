package StringBuilder_StringBuffer;

public class StringBuffer1 {
    public static void main(String[] args) {
        StringBuffer sb1=new StringBuffer("suresh");
        StringBuffer sb2=new StringBuffer("suresh");
        System.out.println(sb1==sb2);
        sb1.append("Kuamr");
        System.out.println(sb1==sb2);
        StringBuffer sb3=new StringBuffer("sureshkuamr");
        System.out.println(sb1==sb3);
    }
}
