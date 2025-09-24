import java.util.ArrayList;
import java.util.Iterator;

public class DemoIterator {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        Iterator<String> it = list.iterator();
        System.out.println("Iterating through the list:");
        while (it.hasNext()) {
            System.out.print(it.next()+" ");
        }
    }
}
