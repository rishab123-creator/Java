import java.util.TreeMap;

public class SearchTreeMap {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");

        String valueToSearch = "Banana";
        boolean found = map.containsValue(valueToSearch);

        if (found) {
            System.out.println("Value '" + valueToSearch + "' found in TreeMap.");
        } else {
            System.out.println("Value not found.");
        }
    }
}
