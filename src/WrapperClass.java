//public class WrapperClass {  // it is example of Autoboxing
//    public static void main(String[] args) {
//        Integer first  = 55;
//
//
//}}

public class WrapperClass{
    public static void main(String[] args) {
        // Primitive data type
        int primitiveInt = 10;
       // System.out.println(primitiveInt);

        // Wrapper class
        Integer wrapperInt = Integer.valueOf(primitiveInt);
        // or
        Integer wrapperInt2 = primitiveInt; // Autoboxing

        System.out.println(wrapperInt); // prints 10
        System.out.println(wrapperInt2); // prints 10

        // Unboxing
        int primitiveInt2 = wrapperInt;
        System.out.println(primitiveInt2); // prints 10
    }
}

