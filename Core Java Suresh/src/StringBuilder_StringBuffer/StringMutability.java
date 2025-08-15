package StringBuilder_StringBuffer;
/*
Strings are always Immutable(version 1.0)
StringBuffer(multiThreaded)(Version 1.0) & StringBuilder(single threaded)(version 1.5) are Mutable
 */
public class StringMutability {
    public static void main(String[] args) {
        String s="suresh";
        String s1="suresh";
        System.out.println(s==s1);
        s+="kumar";
        System.out.println(s==s1);
        String s2="sureshkumar";
        System.out.println(s==s2);
    }
}
