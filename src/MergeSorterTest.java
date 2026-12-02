import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MergeSorterTest {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Random random = new Random();                                          // objekt – slumptalsgenerator

        for (int i = 0; i < 10; i++) {                                         // for-loop – körs 10 gånger
            list.add(random.nextInt(100));                               // lägger till ett slumptal mellan 0 och 99
        }

        System.out.println("Före:  " + list);                                  // skriver ut listan innan sortering

        Sorter<Integer> sorter = SorterFactory.create("merge");                // hämtar algoritmen via fabriken – typen är interfacet Sorter
        sorter.sort(list);                                                     // anropar sort – listan sorteras

        System.out.println("Efter: " + list);                                  // skriver ut listan efter sortering
        System.out.println("Sorterad: " + SortUtils.isSorted(list));           // anropar isSorted – ska skriva true
        System.out.println("Jämförelser: " + sorter.getComparisons());         // skriver ut antal jämförelser
    }
}