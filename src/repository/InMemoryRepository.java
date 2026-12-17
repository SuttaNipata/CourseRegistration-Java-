package repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

//아직 연습이 덜 된 개념이 있어서 클로드한테 도움을 받은 코드. 꼭 이해하고 넘어가기

public class InMemoryRepository<T, ID> implements Repository<T, ID> {
    private final Map<ID, T> store = new HashMap<>();
    private final Function<T, ID> idExtractor;   // Function -> T를 받아서 ID를 리턴해주는 함수 idExtractor
    //나중에 Main에서 Repository<Course, String> courseRepo = new InMemoryRepository<>(Course::getCode);
    //Repository<User, String> userRepo = new InMemoryRepository<>(User::getId); 이런 식으로 사용하는 것임.
    //Course와 User가 각자의 ID를 가져오는 함수가 다른 문제를 이렇게 하면 해결할 수 있3


    public InMemoryRepository(Function<T, ID> idExtractor) {
        if (idExtractor == null) {
            throw new IllegalArgumentException("ID 추출 함수는 필수입니다.");
        }
        this.idExtractor = idExtractor;
    }

    @Override
    public void save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("저장할 대상은 null일 수 없습니다.");
        }
        ID id = idExtractor.apply(entity);   // 매개변수로 받은 엔티티의 타입의 ID 가져오는 함수를 적용한다
        if (id == null) {
            throw new IllegalArgumentException("ID가 null인 대상은 저장할 수 없습니다.");
        }
        store.put(id, entity);               // 같은 ID면 덮어쓰기
    }

    @Override
    public void delete(ID id) {
        store.remove(id);                    // 없는 ID면 무시
    }

    @Override
    public Optional<T> searchById(ID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> searchAll() {
        return List.copyOf(store.values());  // 복사본이라 밖에서 고쳐도 내부는 안전
    }

    @Override
    public boolean checkExistence(ID id) {
        return store.containsKey(id);
    }
}