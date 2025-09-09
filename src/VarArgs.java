public class VarArgs {
    public static void main(String[] args) {
        System.out.println(sum(4,5));
        System.out.println(sum1(4,5,6,7,9));

    }
    public static int sum(int a, int b ) { // 1 sum navachi method banvli
        return a + b;                      //Method ,hantl ka return value ghyychi
    }
    public static int sum1(int...a){ //
        int sum = 0;  //imp
        for (int i : a){  //imp
           sum +=i; //imp
        }           //imp
        return sum; //imp
    }
}