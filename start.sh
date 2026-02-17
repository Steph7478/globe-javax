#!/bin/bash

GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m'

echo -e "${BLUE}--- Iniciando Globo 3D ---${NC}"

if [ ! -d "target" ]; then
    echo -e "${GREEN}Compilando o projeto pela primeira vez...${NC}"
    mvn clean compile
fi

echo -e "${GREEN}Abrindo aplicação...${NC}"
mvn javafx:run

echo -e "${BLUE}Programa encerrado.${NC}"