import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * StateSearch — Boyer-Moore Bad Character Rule Search
 * =====================================================
 * Searches for a user-supplied pattern within the names of the
 * 50 United States using the bad character rule of the Boyer-Moore
 * string-search algorithm.
 *
 * Menu options:
 *   1) Display the text
 *   2) Search
 *   3) Exit program
 */
public class StateSearch {

    // ── Text: 50 US States, one per line ──────────────────────────────────────
    private static final String TEXT =
        "Alabama\nAlaska\nArizona\nArkansas\nCalifornia\n" +
        "Colorado\nConnecticut\nDelaware\nFlorida\nGeorgia\n" +
        "Hawaii\nIdaho\nIllinois\nIndiana\nIowa\n" +
        "Kansas\nKentucky\nLouisiana\nMaine\nMaryland\n" +
        "Massachusetts\nMichigan\nMinnesota\nMississippi\nMissouri\n" +
        "Montana\nNebraska\nNevada\nNew Hampshire\nNew Jersey\n" +
        "New Mexico\nNew York\nNorth Carolina\nNorth Dakota\nOhio\n" +
        "Oklahoma\nOregon\nPennsylvania\nRhode Island\nSouth Carolina\n" +
        "South Dakota\nTennessee\nTexas\nUtah\nVermont\n" +
        "Virginia\nWashington\nWest Virginia\nWisconsin\nWyoming";

    // ── Boyer-Moore: Bad Character Table ─────────────────────────────────────
    /**
     * Build the bad character table for the given pattern.
     * table[c] = rightmost index of character c in the pattern, or -1 if absent.
     * The table covers the full ASCII range (256 entries).
     */
    private static int[] buildBadCharTable(String pattern) {
        int[] table = new int[256];
        Arrays.fill(table, -1);
        for (int i = 0; i < pattern.length(); i++) {
            table[(int) pattern.charAt(i)] = i;
        }
        return table;
    }

    // ── Boyer-Moore: Search ───────────────────────────────────────────────────
    /**
     * Search for all occurrences of {@code pattern} in {@code text} using
     * the Boyer-Moore bad character rule.
     *
     * The search is case-insensitive: both text and pattern are converted to
     * lowercase before comparison; the returned indices refer to positions in
     * the original text.
     *
     * Algorithm steps per alignment:
     *   1. Compare pattern right-to-left against the current text window.
     *   2. On a mismatch at pattern position j:
     *        shift = max(1,  j - badCharTable[text[i + j]])
     *      This aligns the rightmost occurrence of the mismatched text
     *      character inside the pattern with the mismatch position, or
     *      advances by 1 if that would move the pattern backward.
     *   3. On a full match, record the starting index and advance by 1
     *      to detect overlapping occurrences.
     *
     * @param text    the full text to search within
     * @param pattern the substring to find
     * @return list of starting indices (0-based) of every match
     */
    private static List<Integer> boyerMooreSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();

        String lText    = text.toLowerCase();
        String lPattern = pattern.toLowerCase();
        int    n        = lText.length();
        int    m        = lPattern.length();

        if (m == 0 || m > n) return matches;

        int[] badChar = buildBadCharTable(lPattern);
        int   shift   = 0;

        while (shift <= n - m) {
            int j = m - 1;

            // Compare pattern right-to-left
            while (j >= 0 && lPattern.charAt(j) == lText.charAt(shift + j)) {
                j--;
            }

            if (j < 0) {
                // Full match at position `shift`
                matches.add(shift);
                // Advance by 1 to catch overlapping matches
                shift++;
            } else {
                // Bad character rule: align pattern's rightmost occurrence of the
                // mismatched text character with the mismatch position j
                int badCharShift = j - badChar[(int) lText.charAt(shift + j)];
                shift += Math.max(1, badCharShift);
            }
        }

        return matches;
    }

    // ── Menu ─────────────────────────────────────────────────────────────────
    private static void printMenu() {
        System.out.println("\n============================================");
        System.out.println("   State Search — Boyer-Moore Algorithm");
        System.out.println("============================================");
        System.out.println("  1) Display the text");
        System.out.println("  2) Search");
        System.out.println("  3) Exit program");
        System.out.println("============================================");
    }

    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("Select an option (1-3): ");

            if (!scanner.hasNextLine()) break;
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- 50 United States ---");
                    System.out.println(TEXT);
                    break;

                case "2":
                    System.out.print("Enter search pattern: ");
                    if (!scanner.hasNextLine()) break;
                    String pattern = scanner.nextLine();

                    if (pattern.trim().isEmpty()) {
                        System.out.println("Pattern cannot be empty.");
                        break;
                    }

                    List<Integer> matches = boyerMooreSearch(TEXT, pattern);
                    System.out.println();

                    if (matches.isEmpty()) {
                        System.out.println(
                            "Pattern \"" + pattern + "\" not found in text.");
                    } else {
                        System.out.println(
                            "Pattern \"" + pattern + "\" found at " +
                            matches.size() + " location(s).");
                        System.out.println("Indices: " + matches);

                        // Show context: which state(s) contain each match
                        System.out.println("\nMatching state(s):");
                        String[] states = TEXT.split("\n");
                        for (String state : states) {
                            if (state.toLowerCase()
                                     .contains(pattern.toLowerCase())) {
                                System.out.println("  " + state);
                            }
                        }
                    }
                    break;

                case "3":
                    System.out.println("\nExiting program. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println(
                        "Invalid option. Please enter 1, 2, or 3.");
            }
        }

        scanner.close();
    }
}
