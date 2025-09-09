package CollectionS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestingCollections {
    public static void main(String[] args) {
        List<Integer> numlist = new ArrayList<>();
        numlist.add(12);
        numlist.add(1);
        numlist.add(9);
        numlist.add(-14);
        numlist.add(12);
        System.out.println(numlist);
        Collections.sort(numlist);  //Ascending order
        System.out.println(numlist);
    }
}
