import java.util.ArrayList;
import java.util.Collections;

public class ListSortable<E extends Comparable<E>> {
    private ArrayList<E> list = new ArrayList<>();

    public void add(E obj) {
        list.add(obj);
    }

    public void print() {
        Collections.sort(list);
        for (E obj : list) {
            System.out.println(obj);
        }
    }
}
