package hackerrank.algorithms.implementation.ex06_subarraydivision;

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
     * Lily and Ron want to share a chocolate bar. Each of the squares has an integer on it.
     * Lily decides to share a contiguous segment of the bar selected such that:
     * - The length of the segment matches Ron's birth month, and,
     * - The sum of the integers on the squares is equal to his birth day.
     *
     * Determine how many ways she can divide the chocolate.
     *
     * Example:
     * s = [ 2, 2, 1, 3, 2]
     * d = 4
     * m = 2
     *
     * Lily wants to find segments summing to Ron's birth day, d = 4 with a length equalling his birth month,
     * m = 2. In this case, there are two segments meeting her criteria: [2,2] and [1,3].
     */

    /*
     * Complete the 'birthday' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY s
     *  2. INTEGER d
     *  3. INTEGER m
     */

    public static int birthday(List<Integer> s, int d, int m) {
        if (m <= 0 || m > s.size()) {
            return 0;
        }

        // COM STREAM
        /*
        return (int) IntStream.rangeClosed(0, s.size() - m)
                .filter(i -> s.subList(i, i + m).stream()
                        .mapToInt(Integer::intValue)
                        .sum() == d)
                .count();
         */

        // SEM STREAM
        int windowSum = 0;
        for (int i = 0; i < m; i++) {
            windowSum += s.get(i);
        }

        int count = (windowSum == d) ? 1 : 0;

        for (int i = m; i < s.size(); i++) {
            windowSum += s.get(i) - s.get(i - m);
            if (windowSum == d) {
                count++;
            }
        }

        return count;
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> s = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int d = Integer.parseInt(firstMultipleInput[0]);

        int m = Integer.parseInt(firstMultipleInput[1]);

        int result = Result.birthday(s, d, m);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
