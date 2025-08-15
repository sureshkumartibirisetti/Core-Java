package ForEach;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class ForEachSet {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,5,4,3,2,1);
        HashSet<Integer> set=new HashSet<>(list);
        set.forEach(i-> System.out.println(i));
    }
}
