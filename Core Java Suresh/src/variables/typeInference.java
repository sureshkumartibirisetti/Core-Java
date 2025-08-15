package variables;

import java.util.Arrays;

public class typeInference {
    public static void main(String[] args) {
        var a=10;
        var arr=new int[5];
        System.out.println(a);
        System.out.println(Arrays.toString(arr));
    }
}
