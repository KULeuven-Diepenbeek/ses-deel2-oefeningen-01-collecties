import java.util.*;

public class MultiMap<K, V> {
    private final Map<K, Set<V>> map = new HashMap<>();

    public int size() {
        return map.size();
    }

    public void put(K key, V value) {
        var set = map.get(key);
        if (set == null) {
            set = new HashSet<>();
            map.put(key, set);
        }
        set.add(value);
    }

    public Set<V> get(K key) {
        return Collections.unmodifiableSet(map.get(key));
    }

    public void remove(K key, V value) {
        var set = map.get(key);
        if (set != null) {
            set.remove(value);
        }
    }
}
