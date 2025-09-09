package MapEnumChallenges;

public class Enumtest {
    public static void main(String[] args) {
        System.out.println("Printing all the days of the week");
        System.out.println(Day.MONADAY);
        System.out.println(Day.TUESDAY);
        System.out.println(Day.WEDENSDAY);
        System.out.println(Day.THRUSDAY);
        System.out.println(Day.FRIDAY);
        System.out.println(Day.SATURDAY);
        System.out.println(Day.SUNDAY);

        for (Day Day : Day.values()) {
            System.out.println(Day);
            
        }
    }
}
