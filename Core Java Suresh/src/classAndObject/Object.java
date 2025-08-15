package classAndObject;

public class Object {
    public static void main(String[] args) {
        String s="suresh";
        String s2="suresh";
        String s3=new String("suresh");
        System.out.println(s==s2);
        System.out.println(s.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
        System.out.println(s2==s3);
    }
}
