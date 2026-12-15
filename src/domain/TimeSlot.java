package domain;

import java.util.Objects;

public class TimeSlot {
    private final Day day;
    private final int period;
    private static final int MIN = 1;
    private static final int MAX = 9;

    public TimeSlot(Day day, int period) {
        if (period < MIN || period > MAX) {
            throw new IllegalArgumentException("교시는 1~9사이여야 합니다. 입력값:" + period);
        }
        this.day = Objects.requireNonNull(day, "요일은 필수입니다");
        this.period = period;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TimeSlot timeSlot = (TimeSlot) o;
        return period == timeSlot.period && Objects.equals(day, timeSlot.day);
    }

    @Override
    public int hashCode() {
        return Objects.hash(day, period);
    }

    @Override
    public String toString() {
        return this.day + ", " + this.period;
    }

    public boolean overlaps(TimeSlot slot) {
        if (this.day.equals(slot.day) && this.period == slot.period) {
            return true;
        } else return false;
    }

    public Day getDay() {
        return day;
    }

    public int getPeriod() {
        return period;
    }
}
