package hackerrank.algorithms.implementation.ex05_breakingtherecords;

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
     * Example of scores:
     * scores = [12, 24, 10, 24]
     *
     *                            COUNT
     * Game Score Minimum Maximum Min Max
     *    0    12      12      12   0   0
     *    1    24      12      24   0   1
     *    2    10      10      24   1   1
     *    3    24      10      24   1   1
     *
     * Given the scores for a season, determine the number of times the player breaks their records for most
     * and least points scored during the season.
     */

    /*
     * Complete the 'breakingRecords' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts INTEGER_ARRAY scores as parameter.
     */

    public static List<Integer> breakingRecords(List<Integer> scores) {
        // reduce(identidade, acumulador, combinador)

        // IDENTIDADE:
        //   new int[]{scores.get(0), scores.get(0), 0, 0}
        //
        // acc[0]: maior pontuação atual (max)
        // acc[1]: menor pontuação atual (min)
        // acc[2]: quantidade de vezes que max foi superado
        // acc[3]: quantidade de vezes que min foi superado
        // .skip(1): ignora o primeiro elemento porque ele já entra como max e min iniciais,
        //           sem contar como quebra de recorde.

        // ACUMULADOR:
        //   (acc, s) -> ...
        // recebe o estado atual acc e o próximo elemento s do stream. Em vez de alterar acc no lugar,
        // retorna um novo int[4] quando há quebra de recorde, ou devolve o próprio acc se s não quebrou nenhum recorde.

        // COMBINADOR:
        //   (a, b) -> b
        // exigido pela assinatura de 3 argumentos do reduce. Em um stream sequencial, ele não é usado
        // para fundir partes paralelas; aqui ele apenas cumpre o contrato do método.

        // O reduce devolve um int[], mas o método precisa retornar List<Integer>.
        // Por isso, envolvemos em um Stream.of(...).

        return Stream.of(
                scores.stream()
                        .skip(1)
                        .reduce(
                                new int[]{scores.get(0), scores.get(0), 0, 0},
                                (acc, s) -> {
                                    if (s > acc[0])
                                        return new int[]{s, acc[1], acc[2]+1, acc[3]};
                                    if (s < acc[1])
                                        return new int[]{acc[0], s, acc[2], acc[3]+1};
                                    return acc;
                                },
                                (a, b) -> b
                        )
            )
            .map(r -> List.of(r[2], r[3]))
            .findFirst()
            .orElse(List.of(0, 0));
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(System.getenv("OUTPUT_PATH") != null
                ? new FileWriter(System.getenv("OUTPUT_PATH"))
                : new OutputStreamWriter(System.out));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> scores = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = Result.breakingRecords(scores);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
