import java.util.List;

public class SortUtils {

    public static <T extends Comparable<T>> boolean isSorted(List<T> list) {       // statisk generisk metod – returnerar true om listan är sorterad
        for (int i = 0; i < list.size() - 1; i++) {                                // for-loop – går från första till näst sista elementet
            if (list.get(i).compareTo(list.get(i + 1)) > 0) {                      // if-sats – är elementet STÖRRE än nästa? då är ordningen fel
                return false;                                                      // returnerar false direkt – listan är inte sorterad
            }
        }
        return true;
    }

}
