import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Arena {                                                // Arena, som kör tävlingen

    public static void main() {                                     // här startar programmet
        String[] names = {"insertion", "selection", "merge"};

        List<Integer> original = randomList(1000);                 // skapar en lista med 10 slumptal

        for (String name : names) {                                // visar listan för att testa
            List<Integer> copy = new ArrayList<>(original);
            Sorter<Integer> sorter = SorterFactory.create(name);
            sorter.reset();

            long start = System.nanoTime();
            sorter.sort(copy);
            long end = System.nanoTime();

            double ms = (end - start) / 1_000_000.0;

            System.out.println(sorter.getName() + ": "
                    + ms + " ms, "
                    + sorter.getComparisons() + " jämförelser");
        }
    }
    private static List<Integer> randomList(int size) {
        Random random = new Random();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(100_000));
        }
        return list;
    }
    }