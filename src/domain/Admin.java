package domain;

public class Admin extends User {

    public Admin(String id, String password) {
        super(id, password);    // 부모 생성자 호출 (검증도 여기서 실행됨)
    }

    @Override
    public Role getRole() {
        return Role.ADMIN;      // Role enum의 상수 (이름은 본인이 정한 대로)
    }
}