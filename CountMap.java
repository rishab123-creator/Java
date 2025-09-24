import java.util.HashMap;

public class CountMap {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        int size = map.size();
        System.out.println("Number of key-value mappings: " + size);
    }
}
