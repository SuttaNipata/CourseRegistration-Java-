package domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrollment {
    private final String code; //과목코드
    private final String studentNum; //학번
    private LocalDateTime enrollmentTime;
    private EnrollmentStatus enrollmentStatus;


    public Enrollment(String code, String studentNum){
        testConstructor(code,"과목코드");
        testConstructor(studentNum,"학번");
        this.code = code;
        this.studentNum = studentNum;
        this.enrollmentTime = LocalDateTime.now();
        this.enrollmentStatus = EnrollmentStatus.ENROLLED;
    }
    public boolean getEnrollment(){
        if(this.enrollmentStatus == EnrollmentStatus.ENROLLED){
            return true;
        }
        else return false;
    }
    public void cancel(){
        if(this.enrollmentStatus == EnrollmentStatus.ENROLLED){
            this.enrollmentStatus = EnrollmentStatus.CANCELLED;
        }
        else throw new IllegalArgumentException("수강 신청이 되어있는 과목이 아닙니다.");
    }
public void reEnroll(){
    if(this.enrollmentStatus == EnrollmentStatus.CANCELLED){
        this.enrollmentStatus = EnrollmentStatus.ENROLLED;
        enrollmentTime = LocalDateTime.now();
    }
    else throw new IllegalArgumentException("수강 신청이 이미 완료되었습니다.");
    }

    private void testConstructor(String string, String stringName){
        if(string == null ||string.isBlank()){
            throw new IllegalArgumentException(stringName+": 필수 입력입니다.");
        }
    }

    public EnrollmentStatus getEnrollmentStatus() {
        return enrollmentStatus;
    }

    public String getStudentNum() {
        return studentNum;
    }

    public LocalDateTime getEnrollmentTime() {
        return enrollmentTime;
    }

    public String getCode() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Enrollment that = (Enrollment) o;
        return Objects.equals(code, that.code) && Objects.equals(studentNum, that.studentNum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, studentNum);
    }
}
