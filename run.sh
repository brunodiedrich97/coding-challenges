#!/usr/bin/env bash
# Compila tudo e roda um exercício.
# Uso: ./run.sh <parte-do-nome> [arquivo-de-entrada]
#   ./run.sh minimaxsum              (digite a entrada e finalize com Ctrl+D)
#   ./run.sh minimaxsum entrada.txt
#   echo "1 2 3 4 5" | ./run.sh minimaxsum
set -euo pipefail
cd "$(dirname "$0")"

if [ $# -lt 1 ]; then
  echo "Uso: ./run.sh <parte-do-nome> [arquivo-de-entrada]"
  echo "Exercícios disponíveis:"
  find src -name Solution.java | sed 's|^src/||; s|/Solution.java$||' | sort
  exit 1
fi

matches=$(find src -path "*$1*" -name Solution.java | sort)
count=$(printf '%s\n' "$matches" | grep -c . || true)
if [ "$count" -eq 0 ]; then echo "Nenhum exercício encontrado para '$1'"; exit 1; fi
if [ "$count" -gt 1 ]; then echo "Mais de um exercício encontrado para '$1':"; printf '%s\n' "$matches"; exit 1; fi

javac -d out $(find src -name '*.java')
class=$(printf '%s' "$matches" | sed 's|^src/||; s|\.java$||; s|/|.|g')

if [ $# -ge 2 ]; then
  java -cp out "$class" < "$2"
else
  java -cp out "$class"
fi
