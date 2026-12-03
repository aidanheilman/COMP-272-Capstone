package autocomplete;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Interactive, side-by-side autocomplete demo using the full word-count dataset. */
public final class AutocompleteDemo {

    private static final int TOP_K = 10;

    private AutocompleteDemo() { }

    public static void main(String[] args) throws IOException {
        Path datasetPath = args.length == 0
                ? Path.of("data", "count_1w.txt")
                : Path.of(args[0]);
        List<DatasetReader.WordCount> words =
                DatasetReader.readWordCounts(datasetPath, Integer.MAX_VALUE);
        if (words.isEmpty()) {
            throw new IOException("No valid word counts were read from " + datasetPath);
        }

        Dictionary avl = new Solution1();
        Dictionary redBlack = new Solution2RBTree();

        long start = System.nanoTime();
        for (DatasetReader.WordCount entry : words) {
            avl.add(entry.word(), entry.count());
        }
        double avlBuildMs = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        for (DatasetReader.WordCount entry : words) {
            redBlack.add(entry.word(), entry.count());
        }
        double redBlackBuildMs = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf("Loaded %d word-count entries from %s%n", words.size(), datasetPath);
        System.out.printf("AVL: %d words, build %.2f ms%n", avl.size(), avlBuildMs);
        System.out.printf("Red-Black: %d words, build %.2f ms%n", redBlack.size(), redBlackBuildMs);
        System.out.printf(
                "Enter a prefix for the top %d completions (empty prefix matches all; :q quits).%n",
                TOP_K);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String prefix = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
                if (prefix.equals(":q")) {
                    break;
                }

                List<String> avlResults = avl.complete(prefix, TOP_K);
                List<String> redBlackResults = redBlack.complete(prefix, TOP_K);
                System.out.println("Prefix: \"" + prefix + "\"");
                System.out.println("  AVL:       " + formatResults(avl, avlResults));
                System.out.println("  Red-Black: " + formatResults(redBlack, redBlackResults));
            }
        }
    }

    private static String formatResults(Dictionary dictionary, List<String> results) {
        if (results.isEmpty()) {
            return "(no matches)";
        }

        return results.stream()
                .map(word -> word + " (" + dictionary.frequency(word) + ")")
                .toList()
                .toString();
    }
}
