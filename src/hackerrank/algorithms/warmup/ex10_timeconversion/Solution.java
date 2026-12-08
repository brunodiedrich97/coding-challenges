package hackerrank.algorithms.warmup.ex10_timeconversion;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import java.time.*;
import java.time.format.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Given a time in 12-hour AM/PM format, convert it to military (24-hour) time.\
     *
     * For example, if:
     * s = '12:01:00PM' should return '12:01:00'.
     * s = '12:01:00AM' should return '00:01:00'.
     */

    /*
     * Complete the 'timeConversion' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

    public static String timeConversion(String s) {
        return LocalTime.parse(s, DateTimeFormatter.ofPattern("h:mm:ssa", Locale.ENGLISH))
                .format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        String s = bufferedReader.readLine();

        String result = Result.timeConversion(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
