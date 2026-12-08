package hackerrank.algorithms.implementation.ex09_dayoftheprogrammer;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Given a year, y, find the date of the 256th day of that year according to the oficial Russian
     * calendar during that year. Then print it in the format dd.mm.yyyy, where dd is the two-digit day,
     * mm is the two-digit month, and yyyy is y.
     *
     * For example, the given year=1984. 1984 is divisible by 4, so it is a leap year.
     * The 256th day of a leep year after 1918 is September 12, so the answer is 12.09.1984.
     */

    /*
     * Complete the 'dayOfProgrammer' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER year as parameter.
     */

    public static String dayOfProgrammer(int year) {
        return Year.of(year)
                .atDay(256)
                .minusDays(year < 1918 && year % 4 == 0 && year % 100 == 0 ? 1 : 0)
                .plusDays(year == 1918 ? 13 : 0)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        int year = Integer.parseInt(bufferedReader.readLine().trim());

        String result = Result.dayOfProgrammer(year);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
