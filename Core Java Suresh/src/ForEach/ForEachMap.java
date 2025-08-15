package ForEach;

import java.util.HashMap;

public class ForEachMap {
    public static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        map.put("suresh",92020);
        map.put("Geetha",7099);
        map.forEach((s,i)-> System.out.println(s+">>>"+i));
        System.out.println("-----");
//        map.forEach();
    }
}
