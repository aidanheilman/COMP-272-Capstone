# COMP 272/400C — Term Project

## Application A — Autocomplete and Spell-Checking Service

## How to Download the Datasets Used
Our data came from the following websites:
count_1w.txt — norvig.com/ngrams
Several books from https://www.gutenberg.org/
Note: For the benchmark stress test, an alphabetically sorted version of count_1w.txt was used.
This was created in the terminal using the command `sort count_1w.txt > count_1w_sorted.txt`
and added to the data folder.

## How to Run the Interactive Autocomplete Demo
From this folder, compile and run the demo:

```sh
mvn compile
java -cp target/classes autocomplete.AutocompleteDemo
```

The demo loads `data/count_1w.txt` into both the AVL and Red-Black tree solutions,
prints each dictionary's size and build time, then accepts prefixes in the terminal.
For each prefix it displays up to 10 completions from both solutions, including
their frequencies. Enter `:q` to quit. An alternate word-count file can be supplied
as the first argument:

```sh
java -cp target/classes autocomplete.AutocompleteDemo path/to/count_1w.txt
```

## How to Run the Benchmark Harness
On MacOs, to rerun the Benchmark harness, use the command
`java -cp target/test-classes:target/classes autocomplete.benchmarking.BenchmarkFINAL`

This will output the results to the terminal.
To route the results to overwrite the csv file, use:
`java -cp target/test-classes:target/classes autocomplete.benchmarking.BenchmarkFINAL > data.csv`

Note: The benchmark harness is dependent on the source code, count_1w.txt downloaded in the data folder,as well as a lexicgraphically sorted version of count_1w.txt. 

On Windows, to rerun the Benchmark harness, use the command:
`java -cp out autocomplete.benchmarking.BenchmarkFINAL > <filename>.csv`
This also outputs the results to the CSV file.

## How to Recreate the Plots
All plots come directly from the CSV benchmark data.  

For Latency vs. dictionary size: contains, plot the dictionary sizes on the X axis, and the median latency of the contains workloads on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutions.  

For Latency vs. dictionary size: misspellings, plot the dictionary sizes on the X axis, and the median latency of the misspellings workloads on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutions.

For Latency vs. dictionary size: prefix_queries, plot the dictionary sizes on the X axis, and the median latency of the prefix_queries workloads on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutions.

For Latency vs. dictionary size: stress_test, plot the dictionary sizes on the X axis, and the median latency of the stress_test workloads on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutions.

For Latency vs. dictionary size: updates_during_lookups, plot the dictionary sizes on the X axis, and the median latency of the updates_during_lookups workloads on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutions.

For Dictionary construction time vs. size, plot the dictionary sizes on the X axis and the median build time on the Y axis on a logarithmic scale for both the AVL and Red-Black tree solutiions.

For Relative latency: values above 1 favor Red-Black, plot the dictionary sizes on the X axis and the median AVL latency / median Red-Black latency on the Y axis for all of the workloads. 
