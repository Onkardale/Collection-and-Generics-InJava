public class VarArgs1 {
    public static void main(String[] args) {
        MyClass.printMany("Hello", "World", "Good morning ","Mangya", "Krushna","JAva is the bestProgramming language in the word");
    }
}

class MyClass {
    static void printMany(String... elements) {
        for (String element : elements) {
            System.out.println(element);
        }
    }
}

