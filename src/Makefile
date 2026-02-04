JC = javac
JVM = java
OUT_DIR = ../bin
JFLAGS = -d $(OUT_DIR) -cp .
SRC_KNAPSACK = knapsack/*.java
SRC_TESTS = ../tests/*.java
MAIN_CLASS = tests.Benchmark
GEN_CLASS = tests.Generator

default: build
build:
	mkdir -p $(OUT_DIR)
	$(JC) $(JFLAGS) $(SRC_KNAPSACK) $(SRC_TESTS)

run: build
	$(JVM) -cp $(OUT_DIR) $(MAIN_CLASS)

generate: build
	$(JVM) -cp $(OUT_DIR) $(GEN_CLASS)

clean:
	rm -rf $(OUT_DIR)
	rm -f ../tests/rezultate_progresive.csv
	rm -f ../tests/teste_progresive.csv

.PHONY: default build run generate clean