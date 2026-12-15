package domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    // 반복을 줄이는 헬퍼: 코드와 시간표만 바꿔서 과목을 만든다
    private Course createCourse(String code, List<TimeSlot> slots) {
        return new Course(code, "자바기초", 3, "컴퓨터학부", "김덕수", 30, slots);
    }

    // 시간표 하나만 필요할 때 쓰는 편의 메서드
    private Course createCourse(String code, Day day, int period) {
        return createCourse(code, List.of(new TimeSlot(day, period)));
    }

    // ---------- equals / hashCode ----------

    @Test
    void 과목코드가_같으면_다른_정보가_달라도_같은_과목() {
        Course a = new Course("CS101", "자바기초", 4, "컴퓨터학부", "김덕수", 100,
                List.of(new TimeSlot(Day.THU, 1)));
        Course b = new Course("CS101", "불교의이해", 3, "철학과", "부처", 50,
                List.of(new TimeSlot(Day.MON, 2)));

        assertEquals(a, b);
    }

    @Test
    void 과목코드가_다르면_다른_과목() {
        Course a = createCourse("CS101", Day.MON, 1);
        Course b = createCourse("CS102", Day.MON, 1);

        assertNotEquals(a, b);
    }

    @Test
    void 같은_코드의_과목을_HashSet에_넣으면_하나만_남는다() {
        Set<Course> set = new HashSet<>();
        set.add(createCourse("CS101", Day.MON, 1));
        set.add(createCourse("CS101", Day.TUE, 2));

        assertEquals(1, set.size());
    }

    // ---------- 생성자 검증 ----------

    @Test
    void 과목코드가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> createCourse(null, Day.MON, 1));
    }

    @Test
    void 과목코드가_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> createCourse("   ", Day.MON, 1));
    }

    @Test
    void 학점이_0이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Course("CS101", "자바", 0, "컴공", "김", 30,
                        List.of(new TimeSlot(Day.MON, 1))));
    }

    @Test
    void 정원이_0이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Course("CS101", "자바", 3, "컴공", "김", 0,
                        List.of(new TimeSlot(Day.MON, 1))));
    }

    @Test
    void 시간표가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> createCourse("CS101", null));
    }

    @Test
    void 시간표가_비어있으면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> createCourse("CS101", List.of()));
    }

    // ---------- conflictsWith ----------

    @Test
    void 시간표가_완전히_같으면_충돌() {
        Course a = createCourse("CS101", Day.MON, 2);
        Course b = createCourse("CS102", Day.MON, 2);

        assertTrue(a.conflictsWith(b));
    }
}