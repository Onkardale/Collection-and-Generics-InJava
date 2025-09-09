import java.util.HashSet;
import java.util.Set;

public class TestingSet {
    public static void main(String[] args) {
        Set<String > name = new HashSet<>();
//        name.add("Apple");
//        System.out.println(name);
        System.out.println(name.add("Prashant"));
        System.out.println(name.add("KG coding"));
        System.out.println(name.add("Sanchit"));
        System.out.println(name.add("Sanchit")); // Duplicate element mhanje same same elementadd karat nahi
//print amdhi apli kahi pan order yeu shakte
        System.out.println(name);
    }
}
