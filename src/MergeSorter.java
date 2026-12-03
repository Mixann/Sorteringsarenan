import java.util.List;
import java.util.ArrayList;


public class MergeSorter<T extends Comparable<T>> extends AbstractSorter<T> {

    @Override
    public String getName() {                                                  // metod – returnerar namnet
        return "Merge sort";                                                   // namnet som visas
    }

    @Override
    public void sort(List<T> list) {                                           // metod – startpunkten som anropas utifrån
        mergeSort(list, 0, list.size() - 1);                          // sorterar hela listan (index 0 till sista)
    }

    private void mergeSort(List<T> list, int left, int right) {                // sorterar delen mellan left och right
        if (left >= right) {                                                   // if-sats – basfall: 1 element är redan sorterat
            return;
        }
        int mid = (left + right) / 2;                                          // lokal variabel – mitten
        mergeSort(list, left, mid);
        mergeSort(list, mid + 1, right);
        merge(list, left, mid, right);                                         // slår ihop halvorna
    }

    private void merge(List<T> list, int left, int mid, int right) {           // slår ihop två sorterade halvor
        List<T> temp = new ArrayList<>();
        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            if (compare(list.get(i), list.get(j)) <=0) {
                temp.add(list.get(i));
                i++;
            } else {
                temp.add(list.get(j));
                j++;
            }
        }
        while (i <= mid) {
            temp.add(list.get(i));
            i++;
        }
        while (j <= right) {
            temp.add(list.get(j));
            j++;
        }
        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

}