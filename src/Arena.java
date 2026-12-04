import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class Arena {

    public static void main(String[] args) {
        String[] names = {"bubble", "insertion", "selection", "merge"};            // algoritmerna som tävlar
        int[] sizes = {1000, 5000, 10000};                               // storlekarna på listorna

        System.out.println("=== SORTERINGSARENAN ===");

        for (int size : sizes) {
            List<Integer> original = randomList(size);

            List<Integer> sortedList = new ArrayList<>(original);              // kopia av den slumpade listan
            Collections.sort(sortedList);                                      // sorterar kopian

            List<Integer> reversedList = new ArrayList<>(sortedList);          // kopia av den sorterade listan
            Collections.reverse(reversedList);                                 // vänder listan baklänges

            System.out.println();
            System.out.println("Storlek: " + size);                            // vilken storlek som körs

            System.out.println("-- Slumpad lista --");
            runAll(names, original);                                           // kör på slumpad lista

            System.out.println("-- Redan sorterad lista --");
            runAll(names, sortedList);                                         // kör på sorterad lista

            System.out.println("-- Baklänges sorterad lista --");
            runAll(names, reversedList);                                       // kör på baklänges lista
        }
    }

            private static void runAll(String[] names, List<Integer> original) {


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

        private static List<Integer> randomList(int size) {                  // skapar en lista med "size" slumptal
            Random random = new Random();                                    // en slumpgenerator
            List<Integer> list = new ArrayList<>();                          // en tom lista med heltal
            for (int i = 0; i < size; i++) {                                 // for-loop: körs "size" gånger
                list.add(random.nextInt(100_000));                     // lägger till ett slumptal
            }
            return list;
        }
    }