JAVA_FX_LIB ?= $(CURDIR)/.javafx-sdk/lib
OUT := out
JUNIT_STANDALONE := lib/junit-platform-console-standalone-1.10.2.jar
JUNIT_STANDALONE_URL := https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar
OUT_TEST := out/test

.PHONY: compile run test

compile:
	mkdir -p $(OUT)
	javac --release 17 -cp "$(JAVA_FX_LIB)/*" -d $(OUT) src/demo/parallel/*.java

run:
	java --module-path "$(JAVA_FX_LIB)" --add-modules javafx.controls --class-path $(OUT) demo.parallel.Main

$(JUNIT_STANDALONE):
	mkdir -p lib
	curl -fsSL -o $@ $(JUNIT_STANDALONE_URL)

test: $(JUNIT_STANDALONE)
	mkdir -p $(OUT_TEST)
	javac --release 17 -cp $(JUNIT_STANDALONE) -d $(OUT_TEST) \
		src/demo/parallel/Complex.java \
		src/test/java/demo/parallel/ComplexTest.java
	java -jar $(JUNIT_STANDALONE) execute --class-path=$(OUT_TEST) --select-class=demo.parallel.ComplexTest
