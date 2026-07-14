#!/usr/bin/env bash

./mvnw clean test-compile
./mvnw exec:java -Dexec.mainClass=io.will.embabelpoc.EmbabelPocApplication
