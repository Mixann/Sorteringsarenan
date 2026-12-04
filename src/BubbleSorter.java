import java.util.List;

public class BubbleSorter <T extends Comparable<T>> extends AbstractSorter<T> {

    @Override
    public String getName() {
        return "Bubble sort";
    }

    @Override
    public void sort(List<T> list) {
        int n = list.size();
        for (int i =0; i < n - 1; i++) {
            boolean bytt = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (compare(list.get(j), list.get(j + 1)) > 0) {
                    swap(list, j, j + 1);
                    bytt = true;
                }
            }
            if (!bytt) {
                break;
            }
        }

    }
}