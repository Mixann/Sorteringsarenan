import java.util.List;

public class InsertionSorter<T extends Comparable<T>> extends AbstractSorter<T> {

    @Override
    public String getName() {
        return "Insertion sort";
    }

    @Override
    public void sort (List<T> list) {
        for (int i = 1; i < list.size(); i++) {
            int j = i;
            while (j > 0 && compare(list.get(j - 1), list.get(j)) > 0) {
                swap(list, j - 1, j);
                j--;
            }
        }
    }
}
