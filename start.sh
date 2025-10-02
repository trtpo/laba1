#!/bin/bash
set -e

cd "/Users/danil/program/laba1"

OUT_DIR="out"
JUNIT_JAR="junit-4.10.jar"

MODE=$1

rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

if [[ "$MODE" == "run" ]]; then
  echo ">>> Компиляция и запуск приложения..."
  javac \
    --module-path "javafx-sdk-24.0.2/lib" \
    --add-modules javafx.controls,javafx.fxml \
    -d "$OUT_DIR" \
    src/demo/parallel/*.java
  
  cp src/demo/parallel/ControlPane.css "$OUT_DIR/demo/parallel/"
  
  java \
    --module-path "javafx-sdk-24.0.2/lib" \
    --add-modules javafx.controls,javafx.fxml \
    -cp "$OUT_DIR" \
    demo.parallel.Main

elif [[ "$MODE" == "test" ]]; then
  echo ">>> Компиляция основных классов..."
  javac -d "$OUT_DIR" src/demo/parallel/*.java
  
  echo ">>> Компиляция тестов..."
  javac -cp "$OUT_DIR:$JUNIT_JAR" -d "$OUT_DIR" src/Tests/ComplexTest.java

  echo ">>> Запуск тестов..."
  java -cp "$OUT_DIR:$JUNIT_JAR" org.junit.runner.JUnitCore Tests.ComplexTest

else
  echo "Использование: $0 [run|test]"
  exit 1
fi