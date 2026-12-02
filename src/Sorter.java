import java.util.List;

public interface Sorter <T extends Comparable<T>> {

    String getName();                   // abstrakt metod – ska returnera algoritmens namn, t.ex. "Bubble sort"

    void sort(List<T> list);            // abstrakt metod – tar emot en lista och sorterar den (returnerar inget)

    long getComparisons();              // abstrakt metod – returnerar hur många jämförelser som gjordes

    void reset();                       // abstrakt metod – nollställer räknaren inför nästa körning
}
