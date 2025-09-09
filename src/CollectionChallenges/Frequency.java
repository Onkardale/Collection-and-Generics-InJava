package CollectionChallenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Frequency {
    public static void main(String[] args) {
        List<Integer> List = Arrays.asList(1,2,3,4,5,4,3,2,1,1);
        System.out.println(Collections.frequency(List, 1));
        System.out.println(Collections.frequency(List, 3));
        System.out.println(Collections.frequency(List, 7));
    }
}
