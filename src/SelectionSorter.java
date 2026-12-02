import java.util.List;

public class SelectionSorter<T extends Comparable<T>> extends AbstractSorter<T> {


    @Override
    public String getName() {
        return "Selection sort";
    }

    @Override
    public void sort(List<T> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(list, i, minIndex);
            }
        }
    }

}
