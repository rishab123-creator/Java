import java.util.LinkedList;
import java.util.Iterator;

public class iteratelinkedlist {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("One");
        list.add("Two");
        list.add("Three");


        Iterator<String> it = list.descendingIterator();
        System.out.println("LinkedList in reverse order:");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
