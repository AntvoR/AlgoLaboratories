import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    private static class Entry<V> {
        final String key;
        V value;

        Entry(String key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<LinkedList<Entry<V>>> table = new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            table.add(new LinkedList<>());
        }
    }

    private long hashByString(String value) {
        long hash = 0;
        for (char ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    @Override
    public void put(String key, V value) {
        LinkedList<Entry<V>> chain = table.get((int) hashByString(key));
        for (Entry<V> entry : chain) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        chain.add(new Entry<>(key, value));
    }

    @Override
    public V getValue(String key) {
        LinkedList<Entry<V>> chain = table.get((int) hashByString(key));
        for (Entry<V> entry : chain) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    @Override
    public V delete(String key) {
        LinkedList<Entry<V>> chain = table.get((int) hashByString(key));
        Iterator<Entry<V>> iterator = chain.iterator();
        while (iterator.hasNext()) {
            Entry<V> entry = iterator.next();
            if (entry.key.equals(key)) {
                iterator.remove();
                return entry.value;
            }
        }
        return null;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        HashMapImpl<String> map = new HashMapImpl<>();
        String line;
        while ((line = reader.readLine()) != null) {
            StringTokenizer tokens = new StringTokenizer(line);
            String command = tokens.nextToken();
            String key = tokens.nextToken();
            switch (command) {
                case "put":
                    map.put(key, tokens.nextToken());
                    break;
                case "delete":
                    map.delete(key);
                    break;
                case "get":
                    System.out.println(map.getValue(key));
                    break;
            }
        }
    }
}
