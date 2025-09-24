import java.util.ArrayList;

public class insertinarraylist {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("B");
        list.add("C");
        list.add("D");


        list.add(0, "A");

        System.out.println("ArrayList after insertion: " + list);
    }
}
