package org.example.repository;

import java.util.List;
import java.util.Optional;

public interface GenericRepository<T, ID> {
    Optional<T> save(T t);

    List<T> getAll();

    T update(T t);

    Optional<T> getById(ID id);

    boolean delete(ID id);
}
