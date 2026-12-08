package hackerrank.algorithms.warmup.ex06_plusminus;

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
     * Given an array of integers, calculate the ratios of its elements that are positive, negative, and zero.
     * Print the decimal value of each fraction on a new line with 6 places after the decimal.
     *
     * For exemplo, if:
     * arr = [ 1, 1, 0, -1, -1 ]
     *
     * There are n = 5 elements: two positive, two negative and one zero.
     * Their ratios are 2/5 = 0.400000, 2/5 = 0.400000 and 1/5 = 0.200000.
     */

    /*
     * Complete the 'plusMinus' function below.
     *
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static void plusMinus(List<Integer> arr) {
        if (arr == null || arr.isEmpty()) {
            List.of(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO)
                    .forEach(v -> System.out.printf(Locale.US, "%.6f%n", v.setScale(6)));
            return;
        }

        Map<Integer, Long> counts = arr.stream()
                .collect(Collectors.groupingBy(Integer::signum, Collectors.counting()));

        BigDecimal total = BigDecimal.valueOf(arr.size());

        List.of(1, -1, 0).stream()
                .map(sign -> BigDecimal.valueOf(counts.getOrDefault(sign, 0L))
                        .divide(total, 6, RoundingMode.HALF_UP))
                .forEach(ratio -> System.out.printf(Locale.US, "%.6f%n", ratio));
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        Result.plusMinus(arr);

        bufferedReader.close();
    }
}
