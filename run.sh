#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/main/java/movieflix/*.java
java -cp out movieflix.MovieFlixDemo
