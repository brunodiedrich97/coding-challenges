package hackerrank.algorithms.implementation.ex01_gradingstudents;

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
     * Every student receives a grade in the inclusive range from 0 to 100.
     * Any grade less than 40 is a failing grade.
     *
     * Some rules:
     * - If the difference between the grade and the next multiple of 5 is less than 3,
     *   round grade up to the next multiple of 5.
     * - If the value of grade is less than 38, no rounding occurs as the result will still
     *   be a failing grade.
     *
     * Examples:
     * - grade = 84 round to 85 (85 - 84 is less than 3)
     * - grade = 29 do not round (result is less than 38)
     * - grade = 57 do not round (60 - 57 is 3 or higher)
     */

    /*
     * Complete the 'gradingStudents' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts INTEGER_ARRAY grades as parameter.
     */

    public static List<Integer> gradingStudents(List<Integer> grades) {
        if (grades == null || grades.isEmpty()) {
            return List.of();
        }

        int minRoundingGrade = 38;
        int roundingInterval = 5;
        int maxRoundingDiff = 3;

        // X = grade % roundingInterval
        // Y = grade + (roundingInterval - X)

        return grades.stream()
                .filter(Objects::nonNull)
                .map(grade -> {
                    if (grade < minRoundingGrade)
                        return grade;

                    int remainder = grade % roundingInterval;
                    if (remainder == 0)
                        return grade;

                    int nextMultiple = grade + (roundingInterval - remainder);
                    return (nextMultiple - grade < maxRoundingDiff) ? nextMultiple : grade;
                })
                .collect(Collectors.toList());
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        int gradesCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> grades = IntStream.range(0, gradesCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = Result.gradingStudents(grades);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
