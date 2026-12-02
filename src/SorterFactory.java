public class SorterFactory {
    public static <T extends Comparable<T>> Sorter<T> create(String name) {
        return switch (name) {
            // case "bubble" -> new BubbleSorter<>();
            // case "merge" -> new MergeSorter<>();
            // case "insertion" -> new InsertionSorter<>();
            // case "selection" -> new SelectionSorter<>();

            default -> throw new IllegalArgumentException("Okänd algoritm: " + name);
        };
    }
}