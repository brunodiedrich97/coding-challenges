package hackerrank.algorithms.warmup.ex07_staircase;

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
     * This is a staircase of size n = 4:
     *    #
     *   ##
     *  ###
     * ####
     *
     * Its base and height are both equal to n.
     */

    /*
     * Complete the 'staircase' function below.
     *
     * The function accepts INTEGER n as parameter.
     */

    public static void staircase(int n) {
        IntStream.range(0, n)
                .forEach(i -> {
                    System.out.println(" ".repeat(n - i - 1).concat("#".repeat(i + 1)));
                });
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        Result.staircase(n);

        bufferedReader.close();
    }
}
