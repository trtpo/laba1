# Запуск из корня проекта:
#   make compile   — пересборка после правок
#   make run       — запуск приложения
#
# Каталог OpenJFX (внутри распакованного SDK должна быть папка lib/ с jar).
JAVA_FX_LIB ?= $(CURDIR)/.javafx-sdk/lib
OUT := out

.PHONY: compile run

compile:
	mkdir -p $(OUT)
	javac --release 17 -cp "$(JAVA_FX_LIB)/*" -d $(OUT) src/demo/parallel/*.java

run:
	java --module-path "$(JAVA_FX_LIB)" --add-modules javafx.controls --class-path $(OUT) demo.parallel.Main
