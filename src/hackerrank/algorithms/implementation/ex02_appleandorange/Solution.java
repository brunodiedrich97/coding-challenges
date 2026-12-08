package hackerrank.algorithms.implementation.ex02_appleandorange;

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
     * Consider a diagram like this:
     * - A red region denotes the house, where s is the start point, and t is the endpoint.
     * - The apple tree is to the left of the house, and the orange tree is to its right.
     * - Assume the trees are located on a single point, where the apple tree is at point a,
     *   and the orange tree is at point b.
     * - When a fruit falls from its tree, it lands d units of distance from its tree of origin
     *   along the x-axis. A negative value of d means the fruit fell d units to the tree's left,
     *   and a positive value of d means it falls d units to the tree's right.
     *
     * Given the value of d for m apples and n oranges, determine how many apples and oranges
     * will fall on Sam's house (i.e., in the inclusive range [s, t])?
     *
     * For example, Sam's house is between s=7 and t=10. The apple tree is located at a=4 and the
     * orange tree at b=12. There are m=3 apples and n=3 oranges. Apples are thrown apples=[2,3,-4]
     * units distance from a, and oranges=[3,-2,-4] units distance.
     *
     * Adding each apple distance to the position of the tree, they land at [4+2, 4+3, 4+-4]=[6,7,0].
     * Oranges land at [12+3,12+-2,12+-4]=[15,10,8]. One apple and two oranges land in the inclusive
     * range 7-10 so we print:
     * 1
     * 2
     */

    /*
     * Complete the 'countApplesAndOranges' function below.
     *
     * The function accepts following parameters:
     *  1. INTEGER s
     *  2. INTEGER t
     *  3. INTEGER a
     *  4. INTEGER b
     *  5. INTEGER_ARRAY apples
     *  6. INTEGER_ARRAY oranges
     */

    public static void countApplesAndOranges(int s, int t, int a, int b, List<Integer> apples, List<Integer> oranges) {
        Map<String, Long> counters = Stream.concat(
                    apples.stream().map(d -> Map.entry("APPLES", (long) a + d)),
                    oranges.stream().map(d -> Map.entry("ORANGES", (long) b + d))
            )
            .filter(e -> e.getValue() >= s && e.getValue() <= t)
            .collect(Collectors.groupingBy(
                    Map.Entry::getKey,
                    Collectors.counting()
            ));

        System.out.println(counters.getOrDefault("APPLES", 0L));
        System.out.println(counters.getOrDefault("ORANGES", 0L));
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int s = Integer.parseInt(firstMultipleInput[0]);

        int t = Integer.parseInt(firstMultipleInput[1]);

        String[] secondMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int a = Integer.parseInt(secondMultipleInput[0]);

        int b = Integer.parseInt(secondMultipleInput[1]);

        String[] thirdMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int m = Integer.parseInt(thirdMultipleInput[0]);

        int n = Integer.parseInt(thirdMultipleInput[1]);

        List<Integer> apples = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> oranges = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        Result.countApplesAndOranges(s, t, a, b, apples, oranges);

        bufferedReader.close();
    }
}
