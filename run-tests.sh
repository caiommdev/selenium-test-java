#!/bin/bash

echo "Executando testes de automação..."

if ! command -v mvn &> /dev/null; then
    echo "Maven não encontrado"
    exit 1
fi

mkdir -p logs

case "$1" in
    "compile")
        mvn clean compile test-compile
        ;;
    "install")
        mvn clean install -DskipTests
        ;;
    *)
        mvn clean test
        ;;
esac

echo "Execução finalizada!"
echo "Relatórios em target/surefire-reports/"
