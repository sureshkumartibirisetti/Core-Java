package ForEach;

import java.util.Arrays;
import java.util.List;

public class ForEachLists {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,2,3,3,4);
        list.forEach((i)-> System.out.println(i));
        System.out.println("______");
        list.forEach(System.out::println);
    }
}
