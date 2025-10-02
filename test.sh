#!/bin/bash
set -e

SRC_DIR="/Users/danil/program/laba1/src/demo"
TEST_DIR="/Users/danil/program/laba1/src/Tests"
OUT_DIR="out"
MAIN_CLASS="demo.parallel.Main"

JAVAFX_LIB="/Users/danil/program/laba1/javafx-sdk-24.0.2/lib"
JUNIT_JAR="/Users/danil/program/laba1/junit-4.10.jar"
HAMCREST_JAR="/Users/danil/program/laba1/hamcrest-core-1.3.jar"  # Добавьте этот файл

MODE=$1

# Создаем выходную директорию
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

echo ">>> Компиляция основных классов..."
javac \
  --module-path "$JAVAFX_LIB" \
  --add-modules javafx.controls,javafx.fxml \
  -d "$OUT_DIR" \
  $(find "$SRC_DIR" -name "*.java")

# Копируем ресурсы если нужно
if [ -f "$SRC_DIR/parallel/controlPane.css" ]; then
    cp "$SRC_DIR/parallel/controlPane.css" "$OUT_DIR/demo/parallel/controlPane.css" 
fi

echo ">>> Компиляция тестов..."
javac -cp "$OUT_DIR:$JUNIT_JAR:$HAMCREST_JAR" -d "$OUT_DIR" $(find "$TEST_DIR" -name "*.java")

echo ">>> Запуск JUnit тестов..."
java -cp "$OUT_DIR:$JUNIT_JAR:$HAMCREST_JAR" org.junit.runner.JUnitCore Tests.ComplexTest