# StateSearch — Boyer-Moore Bad Character Rule

Java CLI application that searches the names of all 50 US states using the
**bad character rule** of the Boyer-Moore string-search algorithm.

## Run

Requires Java 11 or newer.

```bash
javac StateSearch.java
java StateSearch
```

## Menu

| Option | Action |
|---|---|
| 1 | Display the text (50 state names) |
| 2 | Search for a pattern (case-insensitive) |
| 3 | Exit |

## Example

```
Select an option (1-3): 2
Enter search pattern: ska

Pattern "ska" found at 2 location(s).
Indices: [11, 232]

Matching state(s):
  Alaska
  Nebraska
```

## Algorithm

The **bad character rule** pre-processes the pattern into a 256-entry table mapping
each character to its rightmost position in the pattern (or -1 if absent).

At each alignment, the pattern is compared right-to-left. On a mismatch at pattern
position `j` against text character `c`:

```
shift = max(1,  j - badCharTable[c])
```

This slides the pattern so its rightmost `c` lines up with the mismatch, skipping
alignments that are guaranteed to fail.
