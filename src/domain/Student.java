package domain;

public class Student extends User{
    private final String studentNum; //연산용 x 식별용이기 때문에 문자열로
    private int grade;
    private String name;

    public Student(String name, int grade, String studentNum,String id, String password) {
        super(id, password);
        studentConstructor(name,grade,studentNum);
        this.name = name;
        this.grade = grade;
        this.studentNum = studentNum;

    }
    private static void studentConstructor(String name, int grade, String studentNum) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("이름은 필수 입력입니다.");
        }
        if (grade < 1 || grade > 4) {
            throw new IllegalArgumentException("학년 범위가 맞지 않습니다. (1~4)");
        }
        if (studentNum == null || studentNum.isBlank()) {
            throw new IllegalArgumentException("학번은 필수 입력입니다.");
        }
    }
    @Override
    public Role getRole() {
        return Role.STUDENT;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public String getStudentNum() {
        return studentNum;
    }
}
