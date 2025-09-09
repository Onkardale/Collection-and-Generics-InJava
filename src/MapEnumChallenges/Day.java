package MapEnumChallenges;

public enum Day {
    MONADAY(true),
    TUESDAY(true),
    WEDENSDAY(true),
    THRUSDAY(true),
    FRIDAY(true),
    SATURDAY(true),
    SUNDAY(false);

    private final boolean isWeekday;

    Day(boolean isWeekday) {
        this.isWeekday = isWeekday;
    }
}
