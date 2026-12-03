# COMP 272/400C — Term Project — Starter Code

## Application A — Autocomplete and Spell-Checking Service

Read this file, the main project handout, and the application sheet before you start.
We got the dataset from the following websites:
count_1w.txt — norvig.com/ngrams
https://www.gutenberg.org/
And an alphabetically sort version of count_1w.txt.

On MacOs, to rerun the Benchmark harness, use the command
java -cp target/test-classes:target/classes autocomplete.benchmarking.BenchmarkFINAL 

This will output the results to the terminal.
To route the results to overwrite the csv file, use:
java -cp target/test-classes:target/classes autocomplete.benchmarking.BenchmarkFINAL > data.csv

Note: The benchmark harness is dependent on the source code, count_1w.txt downloaded in the data folder,
as well as a lexicgraphically sorted version of count_1w.txt. 

On Windows, to rerun the Benchmakr harness, use the command:
java -cp out autocomplete.benchmarking.BenchmarkFINAL > results\lookup.csv

This also outputs the results to the CSV file.