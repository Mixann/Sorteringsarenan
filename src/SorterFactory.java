public class SorterFactory {
    public static <T extends Comparable<T>> Sorter<T> create(String name) {
        return switch (name) {
            // case "bubble" -> new BubbleSorter<>();
            // case "merge" -> new MergeSorter<>();
            case "selection" -> new SelectionSorter<>();
            case "insertion" -> new InsertionSorter<>();

            default -> throw new IllegalArgumentException("Okänd algoritm: " + name);
        };
    }
}