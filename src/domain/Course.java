package domain;

import java.util.List;
import java.util.Objects;

public class Course {
    private final String code;    //과목코드
    private final String name;    //과목명
    private final int credit; //학점
    private final String department;  //학과
    private final String professor;   //교수
    private final int capacity;   //정원
    private final List<TimeSlot> timeSlots; //시간표의 리스트

    public Course(String code, String name, int credit, String department,
                  String professor, int capacity, List<TimeSlot> timeSlots) {
        testConstructor(code,"과목코드");
        testConstructor(name,"과목명");
        testConstructor(department,"학과");
        testConstructor(professor,"담당교수");
        if (credit < 1 || credit > 4) {
            throw new IllegalArgumentException("학점은 1~4사이여야 합니다. 입력값:" + credit);
        }
        if(capacity < 1) {
            throw new IllegalArgumentException("총원은 최소 1명입니다. 입력값:" + capacity);
        }
        if (timeSlots == null || timeSlots.isEmpty()) {
            throw new IllegalArgumentException("시간표는 1개 이상 필요합니다.");
        }
        this.code = code;
        this.name = name;
        this.credit = credit;
        this.department = department;
        this.professor = professor;
        this.capacity = capacity;
        this.timeSlots = List.copyOf(timeSlots);

    }
    private void testConstructor(String string, String stringName){
        if(string == null ||string.isBlank()){
            throw new IllegalArgumentException(stringName+": 필수 입력입니다.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    //    public boolean conflictsWith(Course other){
//        for(TimeSlot t : other.timeSlots){
//            for(TimeSlot myt : this.timeSlots){
//                if(myt.overlaps(t)){
//                    return true;
//                }
//            }
//        }
//        return false; // 아래는 stream을 이용한 버전, 동작하는 것은 같음
    public boolean conflictsWith(Course other){
        return this.timeSlots.stream()
                .anyMatch(mine -> other.timeSlots.stream()
                        .anyMatch(mine::overlaps));
    }
    @Override
    public String toString() {
        return this.code + ", " + this.name; //과목 코드와 이름을 보여주는 메서드
    }

    public int getCapacity() {
        return capacity;
    }
    public int getCredit() {
        return credit;
    }
    public String getCode(){
        return code;
    }
    public String getName(){
        return name;
    }
    public String getDepartment(){
        return department;
    }
    public String getProfessor(){
        return professor;
    }
    public List<TimeSlot> getTimeSlot(){
        return timeSlots;
    }
}
