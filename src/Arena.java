import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Arena {

    public static void main(String[] args) {
        String[] names = {"bubble", "insertion", "selection", "merge"};            // algoritmerna som tävlar
        int[] sizes = {1000, 5000, 10000};                               // storlekarna på listorna

        System.out.println("=== SORTERINGSARENAN ===");

        for (int size : sizes) {                                         // yttre for-each-loop: en gång per storlek
            List<Integer> original = randomList(size);                   // ny osorterad lista med "size" tal
            System.out.println();
            System.out.println("Storlek: " + size);                      // vilken storlek som körs

            System.out.printf("%-16s %10s %14s %10s%n",
                    "Algoritm", "Tid (ms)", "Jämförelser", "Sorterad");


            for (String name : names) {                                  // inre for-each-loop: en gång per algoritm
                List<Integer> copy = new ArrayList<>(original);          // kopia, så att alla får samma lista
                Sorter<Integer> sorter = SorterFactory.create(name);     // hämtar algoritmen från fabriken
                sorter.reset();                                          // nollställer räknaren

                long start = System.nanoTime();                          // starttid
                sorter.sort(copy);                                       // sorterar
                long end = System.nanoTime();                            // sluttid

                double ms = (end - start) / 1000000.0;                   // tid i millisekunder
                boolean sorted = SortUtils.isSorted(copy);               // kollar om den blev sorterad?

                System.out.printf("%-16s %10.1f %,14d %10s%n",
                        sorter.getName(),
                        ms,
                        sorter.getComparisons(),
                        sorted ? "ja" : "nej");

            }
        }
    }
        private static List<Integer> randomList(int size) {                  // skapar en lista med "size" slumptal
            Random random = new Random();                                    // en slumpgenerator
            List<Integer> list = new ArrayList<>();                          // en tom lista med heltal
            for (int i = 0; i < size; i++) {                                 // for-loop: körs "size" gånger
                list.add(random.nextInt(100_000));                     // lägger till ett slumptal
            }
            return list;
        }
    }