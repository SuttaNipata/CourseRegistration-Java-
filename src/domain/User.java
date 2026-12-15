package domain;

import java.util.Objects;

public abstract class User {
    private final String id;
    private final String password;

    public User(String id, String password){
        userConstructor(id,password);
        this.id = id;
        this.password = password;
    }
    private static void userConstructor(String id, String password){
        if(id == null || id.isBlank() || password == null || password.isBlank()){
            throw new IllegalArgumentException("아이디 혹은 비밀번호는 필수 입력입니다.");
        }
        if(password.length() < 8 || password.length() > 20){
            throw new IllegalArgumentException("비밀번호는 8자 이상 ~ 20자 이하입니다.");
        }
    }
    public boolean confirmPassword(String password){
        return this.password.equals(password);
    }
    public String getId() {
        return id;
    }
    public abstract Role getRole();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id.equals(user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
