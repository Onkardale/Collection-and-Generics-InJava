import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class CollectionArrayListTesting{
    public static void main(String[] args) {
        List<String> str = new ArrayList(); // jar aplyala String type cha data ghycha asla tar fact
       // List str = new ArrayList(); // apn juthlya pan type cha data geu shakto


        str.add("Prashant");   //0
        str.add("prashant1");  //1
        str.add("prashant2");  //2
       // str.add(1,"Praddep");
        str.add("prashant3");  //3
        str.add("prashant4");  //4
        str.add("prashant5");  //5
        str.add("pra6");  //6
        str.add("pratik7");  //7
        str.add("prashant8");  //8

str.remove(3);
str.set(2,"prasad");
str.indexOf("pratik7");
if (str.contains("pra6")){
    System.out.println(" Hre we go");
}
        System.out.println(str);
        System.out.println(str.get(2));
    }

}

// Almost all done

//class Collection1 implements Collection({
//
//}