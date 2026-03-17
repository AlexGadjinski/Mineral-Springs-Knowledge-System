package app.repository;

import java.util.*;

public abstract class KnowledgeRepository<T> {

    protected final Map<String, T> data = new HashMap<>();

    public Optional<T> findById(String id) {
        return data.containsKey(id) ? Optional.of(data.get(id)) : Optional.empty();
    }

    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    public void saveAll(Map<String, T> objects) {
        data.putAll(objects);
    }

    public boolean exists(String id) {
        return data.containsKey(id);
    }
}
