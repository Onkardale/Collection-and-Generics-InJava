package MapInterface;

import java.util.HashMap;
import java.util.Map;

public class SimpleMap {
    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("Prashant",34);
        map.put("Apple",34);
        map.put("Kanha",334);
        map.put("okkk",3);
        System.out.println(map.size());
        System.out.println(map);
        System.out.println(map.get("Prashant"));
        System.out.println(map.get("gita"));
        System.out.println(map.remove("okkk"));
        System.out.println(map);

    }
}
