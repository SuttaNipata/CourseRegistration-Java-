package domain;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    // 반복을 줄이는 헬퍼: 아이디와 비밀번호만 바꿔서 학생을 만든다
    private Student createStudent(String id, String password) {
        return new Student("홍길동", 2, "2024001", id, password);
    }

    // ---------- 비밀번호 확인 ----------

    @Test
    void 비밀번호가_맞으면_true() {
        User user = createStudent("hong", "password123");

        assertTrue(user.confirmPassword("password123"));
    }

    @Test
    void 비밀번호가_틀리면_false() {
        User user = createStudent("hong", "password123");

        assertFalse(user.confirmPassword("wrongpass99"));
    }

    @Test
    void 비밀번호_확인에_null을_넣어도_예외없이_false() {
        User user = createStudent("hong", "password123");

        assertFalse(user.confirmPassword(null));
    }

    // ---------- User 생성자 검증 ----------

    @Test
    void 아이디가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin(null, "password123"));
    }

    @Test
    void 아이디가_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin("   ", "password123"));
    }

    @Test
    void 비밀번호가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin("admin", null));
    }

    @Test
    void 비밀번호가_7자면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin("admin", "1234567"));
    }

    @Test
    void 비밀번호가_21자면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin("admin", "a".repeat(21)));
    }

    @Test
    void 비밀번호가_8자와_20자면_정상_생성() {
        assertDoesNotThrow(() -> new Admin("admin1", "a".repeat(8)));
        assertDoesNotThrow(() -> new Admin("admin2", "a".repeat(20)));
    }

    // ---------- Student 생성자 검증 ----------

    @Test
    void 이름이_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(null, 2, "2024001", "hong", "password123"));
    }

    @Test
    void 이름이_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("   ", 2, "2024001", "hong", "password123"));
    }

    @Test
    void 학년이_0이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("홍길동", 0, "2024001", "hong", "password123"));
    }

    @Test
    void 학년이_5면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("홍길동", 5, "2024001", "hong", "password123"));
    }

    @Test
    void 학년이_1과_4면_정상_생성() {
        assertDoesNotThrow(() -> new Student("홍길동", 1, "2024001", "hong1", "password123"));
        assertDoesNotThrow(() -> new Student("홍길동", 4, "2024002", "hong2", "password123"));
    }

    @Test
    void 학번이_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("홍길동", 2, null, "hong", "password123"));
    }

    @Test
    void 학번이_공백뿐이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("홍길동", 2, "  ", "hong", "password123"));
    }

    // ---------- getter ----------

    @Test
    void 학생을_만들면_입력한_값이_그대로_나온다() {
        Student student = new Student("홍길동", 3, "2024001", "hong", "password123");

        assertEquals("홍길동", student.getName());
        assertEquals(3, student.getGrade());
        assertEquals("2024001", student.getStudentNum());
        assertEquals("hong", student.getId());
    }

    // ---------- equals / hashCode ----------

    @Test
    void 아이디가_같으면_다른_정보가_달라도_같은_사용자() {
        Student a = new Student("홍길동", 1, "2024001", "hong", "password123");
        Student b = new Student("김철수", 4, "2020999", "hong", "different999");

        assertEquals(a, b);
    }

    @Test
    void 아이디가_다르면_다른_사용자() {
        Student a = createStudent("hong", "password123");
        Student b = createStudent("kim", "password123");

        assertNotEquals(a, b);
    }

    @Test
    void 같은_아이디의_사용자를_HashSet에_넣으면_하나만_남는다() {
        Set<User> set = new HashSet<>();
        set.add(createStudent("hong", "password123"));
        set.add(createStudent("hong", "password456"));

        assertEquals(1, set.size());
    }

    // ---------- 다형성 ----------

    @Test
    void User_타입_변수로_호출해도_각자_맞는_역할이_나온다() {
        User student = createStudent("hong", "password123");
        User admin = new Admin("admin", "password123");

        assertEquals(Role.STUDENT, student.getRole());
        assertEquals(Role.ADMIN, admin.getRole());
    }
}