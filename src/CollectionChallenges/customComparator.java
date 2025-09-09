package CollectionChallenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class customComparator {
     public static void main(String[] args) {
         List<String> list = Arrays.asList("Bear","Lion","Ant");
         System.out.println();
         sortInDesecnding(list);
     }
     public static void sortInDesecnding(List<String> stringslist){
         Collections.sort(stringslist);
     }
}
