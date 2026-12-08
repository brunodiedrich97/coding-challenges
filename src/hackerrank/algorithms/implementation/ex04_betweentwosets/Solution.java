package hackerrank.algorithms.implementation.ex04_betweentwosets;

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
     * There will be two arrays of integers. Determine all integers that satisfy the following two conditions:
     * 1. The elements of the first array are all factors of the integer being considered.
     * 2. The integer being considered is a factor of all elements of the second array.
     *
     * Example:
     * a = [2, 6]
     * b = [24, 36]
     *
     * There are two numbers between the arrays: 6 and 12.
     * 6 % 2 = 0
     * 6 % 6 = 0
     * 24 % 6 = 0
     * 36 % 6 = 0
     *
     * 12 % 2 = 0
     * 12 % 6 = 0
     * 24 % 12 = 0
     * 36 % 12 = 0
     *
     * Return 2.
     */

    /*
     * Complete the 'getTotalX' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY a
     *  2. INTEGER_ARRAY b
     */

    public static int getTotalX(List<Integer> a, List<Integer> b) {
        // Collections.max(a) catches the initial value
        // Collections.min(b) catcher the end value
        // rangeClosed includes the last value in the loop
        return (int) IntStream.rangeClosed(Collections.max(a), Collections.min(b))
                .filter(x -> a.stream().allMatch(el -> x % el == 0) && b.stream().allMatch(el -> el % x == 0))
                .count();
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int m = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int total = Result.getTotalX(arr, brr);

        bufferedWriter.write(String.valueOf(total));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
