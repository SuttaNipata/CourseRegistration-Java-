package repository;

import domain.Admin;
import domain.Course;
import domain.Day;
import domain.Student;
import domain.TimeSlot;
import domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRepositoryTest {

    private Repository<Course, String> courseRepo;

    // 각 테스트가 시작되기 전에 매번 실행됨 → 테스트마다 빈 저장소로 시작
    @BeforeEach
    void setUp() {
        courseRepo = new InMemoryRepository<>(Course::getCode);
    }

    private Course createCourse(String code, String name) {
        return new Course(code, name, 3, "컴퓨터학부", "김덕수", 30,
                List.of(new TimeSlot(Day.MON, 1)));
    }

    // ---------- 생성 ----------

    @Test
    void ID_추출_함수가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new InMemoryRepository<Course, String>(null));
    }

    // ---------- save / searchById ----------

    @Test
    void 저장한_과목을_ID로_찾을_수_있다() {
        Course course = createCourse("CS101", "자바기초");
        courseRepo.save(course);

        Optional<Course> found = courseRepo.searchById("CS101");

        assertTrue(found.isPresent());
        assertSame(course, found.get());
    }

    @Test
    void 없는_ID로_찾으면_비어있는_Optional() {
        Optional<Course> found = courseRepo.searchById("NONE");

        assertTrue(found.isEmpty());
    }

    @Test
    void null_엔티티를_저장하면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> courseRepo.save(null));
    }

    @Test
    void 같은_ID로_다시_저장하면_마지막_객체로_덮어쓴다() {
        Course first = createCourse("CS101", "자바기초");
        Course second = createCourse("CS101", "자바심화");
        courseRepo.save(first);

        courseRepo.save(second);

        assertSame(second, courseRepo.searchById("CS101").get());
        assertEquals(1, courseRepo.searchAll().size());
    }

    // ---------- checkExistence ----------

    @Test
    void 저장하기_전에는_존재하지_않는다() {
        assertFalse(courseRepo.checkExistence("CS101"));
    }

    @Test
    void 저장한_뒤에는_존재한다() {
        courseRepo.save(createCourse("CS101", "자바기초"));

        assertTrue(courseRepo.checkExistence("CS101"));
    }

    // ---------- delete ----------

    @Test
    void 삭제하면_더_이상_찾을_수_없다() {
        courseRepo.save(createCourse("CS101", "자바기초"));

        courseRepo.delete("CS101");

        assertTrue(courseRepo.searchById("CS101").isEmpty());
        assertFalse(courseRepo.checkExistence("CS101"));
    }

    @Test
    void 없는_ID를_삭제해도_예외가_나지_않는다() {
        assertDoesNotThrow(() -> courseRepo.delete("NONE"));
    }

    @Test
    void 하나를_삭제해도_다른_과목은_남는다() {
        courseRepo.save(createCourse("CS101", "자바기초"));
        courseRepo.save(createCourse("CS102", "자료구조"));

        courseRepo.delete("CS101");

        assertTrue(courseRepo.checkExistence("CS102"));
        assertEquals(1, courseRepo.searchAll().size());
    }

    // ---------- searchAll ----------

    @Test
    void 비어있는_저장소의_전체_조회는_빈_리스트() {
        assertTrue(courseRepo.searchAll().isEmpty());
    }

    @Test
    void 전체_조회는_저장한_개수만큼_나온다() {
        courseRepo.save(createCourse("CS101", "자바기초"));
        courseRepo.save(createCourse("CS102", "자료구조"));

        assertEquals(2, courseRepo.searchAll().size());
    }

    @Test
    void 전체_조회_결과를_수정하려_하면_예외() {
        courseRepo.save(createCourse("CS101", "자바기초"));
        List<Course> all = courseRepo.searchAll();

        assertThrows(UnsupportedOperationException.class,
                () -> all.add(createCourse("CS999", "침입자")));
    }

    @Test
    void 전체_조회_후_저장해도_이전에_받은_결과는_그대로() {
        courseRepo.save(createCourse("CS101", "자바기초"));
        List<Course> before = courseRepo.searchAll();

        courseRepo.save(createCourse("CS102", "자료구조"));

        assertEquals(1, before.size());   // 복사본이라 나중 저장의 영향을 받지 않음
        assertEquals(2, courseRepo.searchAll().size());
    }

    // ---------- 제네릭: 다른 엔티티, 다른 규칙 ----------

    @Test
    void 사용자_저장소에는_학생과_관리자를_함께_저장할_수_있다() {
        Repository<User, String> userRepo = new InMemoryRepository<>(User::getId);
        Student student = new Student("홍길동", 2, "2024001", "hong", "password123");
        Admin admin = new Admin("admin", "password123");

        userRepo.save(student);
        userRepo.save(admin);

        assertSame(student, userRepo.searchById("hong").get());
        assertSame(admin, userRepo.searchById("admin").get());
    }

    @Test
    void 꺼낸_사용자도_각자_맞는_역할을_가진다() {
        Repository<User, String> userRepo = new InMemoryRepository<>(User::getId);
        userRepo.save(new Student("홍길동", 2, "2024001", "hong", "password123"));
        userRepo.save(new Admin("admin", "password123"));

        assertEquals(domain.Role.STUDENT, userRepo.searchById("hong").get().getRole());
        assertEquals(domain.Role.ADMIN, userRepo.searchById("admin").get().getRole());
    }

    @Test
    void 서로_다른_저장소는_데이터가_섞이지_않는다() {
        Repository<User, String> userRepo = new InMemoryRepository<>(User::getId);
        courseRepo.save(createCourse("CS101", "자바기초"));
        userRepo.save(new Admin("admin", "password123"));

        assertTrue(userRepo.searchById("CS101").isEmpty());
        assertTrue(courseRepo.searchById("admin").isEmpty());
        assertEquals(1, courseRepo.searchAll().size());
        assertEquals(1, userRepo.searchAll().size());
    }

    // ---------- ID 추출 규칙이 실제로 쓰이는지 ----------

    @Test
    void 규칙이_null_ID를_돌려주면_저장할_수_없다() {
        Repository<Course, String> brokenRepo = new InMemoryRepository<>(course -> null);

        assertThrows(IllegalArgumentException.class,
                () -> brokenRepo.save(createCourse("CS101", "자바기초")));
    }
}