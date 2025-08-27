package dao;

import java.util.List;

public interface GenericDao<T> {
    void add(T obj);
    T getById(int id);
    List<T> getAll();
}
