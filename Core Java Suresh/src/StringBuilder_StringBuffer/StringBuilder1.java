package StringBuilder_StringBuffer;

public class StringBuilder1 {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Suresh");
        StringBuilder sb1=new StringBuilder("Suresh");
        System.out.println(sb.equals(sb1));//compares addresses
        System.out.println(sb.compareTo(sb1));//compares values
        sb.insert(0,"T ");
        sb.deleteCharAt(1);
        sb.delete(0,1);
        sb.reverse();
        sb.ensureCapacity(100);//to set minimum capacity
        System.out.println(sb.capacity());//default: 16 size
        System.out.println(sb.toString());

    }
}
