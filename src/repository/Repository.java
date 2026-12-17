package repository;
import java.util.List;
import java.util.Optional;

public interface Repository <T,ID> {
    public abstract void save(T t);

    public abstract void delete(ID id);

    public abstract Optional<T> searchById(ID id);

    public abstract List<T> searchAll();

    public abstract boolean checkExistence(ID id);
}
