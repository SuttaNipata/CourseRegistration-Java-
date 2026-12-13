package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TimeSlotTest {

    @Test
    void 요일과_교시가_같으면_equals는_true() {
        TimeSlot a = new TimeSlot(Day.MON, 2);
        TimeSlot b = new TimeSlot(Day.MON, 2);

        assertEquals(a, b);
    }
    @Test
    void 요일이_다르면_equals는_false() {
        TimeSlot a = new TimeSlot(Day.SUN, 2);
        TimeSlot b = new TimeSlot(Day.MON, 2);

        assertNotEquals(a, b);
    }
    @Test
    void 시간이_다르면_equals는_false() {
        TimeSlot a = new TimeSlot(Day.MON, 1);
        TimeSlot b = new TimeSlot(Day.MON, 2);

        assertNotEquals(a, b);
    }
    @Test
    void 교시가_0이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> new TimeSlot(Day.MON, 0));
    }

    @Test
    void 교시가_10이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> new TimeSlot(Day.MON, 10));
    }

    @Test
    void 교시가_1이나_9면_정상_생성() {
        assertDoesNotThrow(() -> new TimeSlot(Day.MON, 1));
        assertDoesNotThrow(() -> new TimeSlot(Day.MON, 9));
    }
}