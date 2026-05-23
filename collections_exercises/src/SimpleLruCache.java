import java.util.LinkedHashMap;
import java.util.Map;

public class SimpleLruCache {
    private int capacity;
    private LinkedHashMap<String, Integer> values;

    public SimpleLruCache(int capacity) {
        this.capacity = capacity;
        this.values = new LinkedHashMap<>();
    }

    public void put(String key, int value) {
        if (values.containsKey(key)) {
            values.remove(key);
        }

        if (values.size() == capacity) {
            String firstKey = values.keySet().iterator().next();
            values.remove(firstKey);
        }

        values.put(key, value);
    }

    public Integer get(String key) {
        if (!values.containsKey(key)) {
            return null;
        }

        Integer value = values.remove(key);
        values.put(key, value);
        return value;
    }

    public void printCache() {
        for (Map.Entry<String, Integer> entry : values.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
