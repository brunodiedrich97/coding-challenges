package hackerrank.algorithms.implementation.ex03_numberlinejumps;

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
     * Given two kangaroos on a number line ready to jump in the positive direction (i.e, toward positive infinity).
     * - The first starts at location x1 and moves at a rate of v1 meters per jump.
     * - The second starts at location x2 and moves at a rate of v2 meteres per jump.
     *
     * You have to figure out a way to get both kangaroos at the same location at the same time as part of the show.
     * If it is possiblem, return YES, otherwise return NO.
     *
     * Example:
     * x1 = 2;
     * v1 = 1;
     * x2 = 1;
     * v2 = 2.
     *
     * After one jump, they are both at x=3 (x1+v1 = 2 + 1, x2+v2 = 1 + 2), so the answer is YES.
     */

    /*
     * Complete the 'kangaroo' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts following parameters:
     *  1. INTEGER x1
     *  2. INTEGER v1
     *  3. INTEGER x2
     *  4. INTEGER v2
     */

    public static String kangaroo(int x1, int v1, int x2, int v2) {
        return (v1 > v2 && (x2 - x1) % (v1 - v2) == 0) ? "YES" : "NO";
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int x1 = Integer.parseInt(firstMultipleInput[0]);

        int v1 = Integer.parseInt(firstMultipleInput[1]);

        int x2 = Integer.parseInt(firstMultipleInput[2]);

        int v2 = Integer.parseInt(firstMultipleInput[3]);

        String result = Result.kangaroo(x1, v1, x2, v2);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
