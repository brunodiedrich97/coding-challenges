package hackerrank.algorithms.implementation.ex08_migratorybirds;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Given an array of bird sightings where every element represents a bird type id, determine the id of the most
     * frequently sighted type. If more than 1 type has been spotted that maximum amount, return the smallest of
     * their ids.
     *
     * Example:
     * arr = [ 1, 1, 2, 2, 3 ]
     *
     * There are two each of types 1 and 2, and one sighting of type 3. Pick the lower of the two types seen twice:
     * type 1.
     */

    /*
     * Complete the 'migratoryBirds' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static int migratoryBirds(List<Integer> arr) {
        // .max(...) escolhe o elemento maior segundo o Comparator.
        // Map.Entry.<Integer, Long>comparingByValue() compara a quantidade de aparições (count) e escolhe a maior

        // Se empatar no count, o desempate precisa escolher o menor número (key).
        // Como .max() pega o maior segundo o comparador, inverter a ordem da chave com Comparator.reverseOrder()
        // faz com que o menor número seja considerado "maior" no critério de desempate e vença a disputa.

        return arr.stream()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.<Integer, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey(Comparator.reverseOrder())))
                .map(Map.Entry::getKey)
                .orElse(-1);
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int result = Result.migratoryBirds(arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
