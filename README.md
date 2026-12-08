# coding-challenges

Minhas soluções de desafios de programação do [HackerRank](https://www.hackerrank.com/), escritas em Java.

## Pré-requisitos

- **JDK 11 ou mais recente** (o projeto no IntelliJ usa o Temurin 22)
- Opcional: **IntelliJ IDEA**

Para ver se o JDK está instalado:

```bash
java -version
javac -version
```

## Estrutura

Cada exercício fica no seu próprio pacote. Assim, as classes `Result` e `Solution` geradas pelo HackerRank não entram em conflito.

```
coding-challenges/
├── run.sh                      # script para compilar e executar pelo terminal
├── src/
│   └── hackerrank/
│       └── algorithms/
│           ├── warmup/
│           │   ├── ex01_solvemefirst/Solution.java
│           │   └── ...
│           └── implementation/
│               ├── ex01_gradingstudents/Solution.java
│               └── ...
└── out/                        # classes compiladas (gerada, ignorada pelo git)
```

## Como executar

### Pelo terminal com `run.sh`

O script compila tudo em `out/` e roda o exercício cujo caminho contém o texto informado.

```bash
./run.sh                               # lista os exercícios disponíveis
./run.sh minimaxsum                    # digita a entrada e finaliza com Ctrl+D
echo "1 2 3 4 5" | ./run.sh minimaxsum # entrada via pipe
./run.sh minimaxsum entrada.txt        # entrada a partir de um arquivo
```

Se o texto corresponder a mais de um exercício (por exemplo `ex01`), o script lista as opções. Use um nome mais específico.

Se aparecer `Permission denied`, dê permissão de execução uma vez:

```bash
chmod +x run.sh
```

### Pelo terminal com `javac` e `java`

```bash
javac -d out $(find src -name '*.java')
echo "1 2 3 4 5" | java -cp out hackerrank.algorithms.warmup.ex08_minimaxsum.Solution
```

### Pelo IntelliJ IDEA

1. Abra a pasta do projeto.
2. Abra o `Solution.java` do exercício.
3. Clique no ▶ ao lado do método `main`.
4. Digite a entrada no console e pressione Enter.

A pasta `src` já está marcada como pasta de código-fonte. Se não estiver, clique com o botão direito nela e escolha **Mark Directory as → Sources Root**.

### Sobre a saída

O template do HackerRank escreve o resultado no arquivo indicado pela variável `OUTPUT_PATH`. Nas soluções deste repositório, quando essa variável não existe, a saída vai para o console. Por isso funciona tanto localmente quanto no HackerRank.

## Enviar uma solução ao HackerRank

Copie o arquivo inteiro **sem a linha `package ...;`** do topo. O HackerRank não aceita declaração de pacote.

## Adicionar um novo exercício

1. Crie a pasta `src/hackerrank/algorithms/<categoria>/exNN_nome/`.
2. Crie dentro dela o arquivo `Solution.java`, começando com:
   ```java
   package hackerrank.algorithms.<categoria>.exNN_nome;
   ```
3. Cole o template do HackerRank logo abaixo.
4. Se o template usar `OUTPUT_PATH`, troque `new FileWriter(System.getenv("OUTPUT_PATH"))` por:
   ```java
   System.getenv("OUTPUT_PATH") != null
           ? new FileWriter(System.getenv("OUTPUT_PATH"))
           : new OutputStreamWriter(System.out)
   ```

## Exercícios

### Algorithms › Warmup

| #  | Exercício             | Status |
|----|-----------------------|--------|
| 01 | Solve Me First        | ✅     |
| 02 | Simple Array Sum      | ✅     |
| 03 | Compare the Triplets  | ✅     |
| 04 | A Very Big Sum        | ✅     |
| 05 | Diagonal Difference   | ✅     |
| 06 | Plus Minus            | ✅     |
| 07 | Staircase             | ✅     |
| 08 | Mini-Max Sum          | ✅     |
| 09 | Birthday Cake Candles | ✅     |
| 10 | Time Conversion       | ✅     |

### Algorithms › Implementation

| #  | Exercício                 | Status |
|----|---------------------------|--------|
| 01 | Grading Students          | ✅     |
| 02 | Apple and Orange          | ✅     |
| 03 | Number Line Jumps         | ✅     |
| 04 | Between Two Sets          | ✅     |
| 05 | Breaking the Records      | ✅     |
| 06 | Subarray Division         | ✅     |
| 07 | Divisible Sum Pairs       | ✅     |
| 08 | Migratory Birds           | ✅     |
| 09 | Day of the Programmer     | ✅     |
| 10 | Bill Division             | ✅     |
| 11 | Sales by Match            | 🚧     |
