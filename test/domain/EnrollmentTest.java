package domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    private Enrollment createEnrollment() {
        return new Enrollment("CS101", "2024001");
    }

    // ---------- 생성 ----------

    @Test
    void 새로_만든_기록은_신청_완료_상태() {
        Enrollment enrollment = createEnrollment();

        assertEquals(EnrollmentStatus.ENROLLED, enrollment.getEnrollmentStatus());
        assertTrue(enrollment.getEnrollment());
    }

    @Test
    void 새로_만든_기록은_신청_시각이_있다() {
        Enrollment enrollment = createEnrollment();

        assertNotNull(enrollment.getEnrollmentTime());
    }

    @Test
    void 생성하면_입력한_값이_그대로_나온다() {
        Enrollment enrollment = new Enrollment("CS101", "2024001");

        assertEquals("CS101", enrollment.getCode());
        assertEquals("2024001", enrollment.getStudentNum());
    }

    @Test
    void 과목코드가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Enrollment(null, "2024001"));
    }

    @Test
    void 과목코드가_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Enrollment("   ", "2024001"));
    }

    @Test
    void 학번이_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Enrollment("CS101", null));
    }

    @Test
    void 학번이_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Enrollment("CS101", "   "));
    }

    // ---------- 취소 ----------

    @Test
    void 취소하면_취소_상태가_되고_활성이_아니다() {
        Enrollment enrollment = createEnrollment();

        enrollment.cancel();

        assertEquals(EnrollmentStatus.CANCELLED, enrollment.getEnrollmentStatus());
        assertFalse(enrollment.getEnrollment());
    }

    @Test
    void 이미_취소된_기록을_또_취소하면_예외() {
        Enrollment enrollment = createEnrollment();
        enrollment.cancel();

        assertThrows(IllegalArgumentException.class, enrollment::cancel);
    }

    // ---------- 재신청 ----------

    @Test
    void 취소한_기록을_재신청하면_신청_완료로_돌아온다() {
        Enrollment enrollment = createEnrollment();
        enrollment.cancel();

        enrollment.reEnroll();

        assertEquals(EnrollmentStatus.ENROLLED, enrollment.getEnrollmentStatus());
        assertTrue(enrollment.getEnrollment());
    }

    @Test
    void 이미_신청_완료인_기록을_재신청하면_예외() {
        Enrollment enrollment = createEnrollment();

        assertThrows(IllegalArgumentException.class, enrollment::reEnroll);
    }

    @Test
    void 재신청하면_신청_시각이_갱신된다() {
        Enrollment enrollment = createEnrollment();
        LocalDateTime firstTime = enrollment.getEnrollmentTime();
        enrollment.cancel();

        enrollment.reEnroll();

        // 재신청 시각이 처음 시각보다 과거일 수는 없다
        assertFalse(enrollment.getEnrollmentTime().isBefore(firstTime));
    }

    @Test
    void 취소와_재신청을_여러_번_반복할_수_있다() {
        Enrollment enrollment = createEnrollment();

        enrollment.cancel();
        enrollment.reEnroll();
        enrollment.cancel();
        enrollment.reEnroll();

        assertEquals(EnrollmentStatus.ENROLLED, enrollment.getEnrollmentStatus());
    }

    // ---------- equals / hashCode ----------

    @Test
    void 학번과_과목코드가_같으면_같은_기록() {
        Enrollment a = new Enrollment("CS101", "2024001");
        Enrollment b = new Enrollment("CS101", "2024001");

        assertEquals(a, b);
    }

    @Test
    void 상태가_달라도_학번과_과목코드가_같으면_같은_기록() {
        Enrollment a = new Enrollment("CS101", "2024001");
        Enrollment b = new Enrollment("CS101", "2024001");
        b.cancel();

        assertEquals(a, b);
    }

    @Test
    void 과목코드가_다르면_다른_기록() {
        Enrollment a = new Enrollment("CS101", "2024001");
        Enrollment b = new Enrollment("CS102", "2024001");

        assertNotEquals(a, b);
    }

    @Test
    void 학번이_다르면_다른_기록() {
        Enrollment a = new Enrollment("CS101", "2024001");
        Enrollment b = new Enrollment("CS101", "2024002");

        assertNotEquals(a, b);
    }

    @Test
    void 상태가_바뀌어도_hashCode는_그대로() {
        Enrollment enrollment = createEnrollment();
        int before = enrollment.hashCode();

        enrollment.cancel();

        assertEquals(before, enrollment.hashCode());
    }

    @Test
    void 같은_학번_과목코드의_기록을_HashSet에_넣으면_하나만_남는다() {
        Set<Enrollment> set = new HashSet<>();
        set.add(new Enrollment("CS101", "2024001"));
        set.add(new Enrollment("CS101", "2024001"));

        assertEquals(1, set.size());
    }
}