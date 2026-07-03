class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }
}

public class PairDemo {
    public static void main(String[] args) {
        Pair<String, Integer> account = new Pair<>("User_ID", 9920);
        System.out.println("Key: " + account.getKey() + ", Value: " + account.getValue());
    }
}