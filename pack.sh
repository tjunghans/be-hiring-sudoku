#!/bin/bash
# Simple script to create a zip suitable to send to candidates

PROJECT_POM_VERSION=$(mvn help:evaluate -Dexpression=project.version -q -DforceStdout)
zip -r be-hiring-sudoku-${PROJECT_POM_VERSION}.zip \
 pom.xml \
 src
