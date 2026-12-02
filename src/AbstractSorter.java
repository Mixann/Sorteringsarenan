import java.util.List;

public abstract class AbstractSorter <T extends Comparable<T>> implements Sorter <T> {

    private long comparisons;

    protected int compare(T a, T b) {
        comparisons++;
        return a.compareTo(b);
    }

    protected void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public void reset() {
        comparisons = 0;
    }

}
