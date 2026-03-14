#!/bin/bash
# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "Maven could not be found. Please install it with 'sudo apt install maven'"
    exit
fi

echo "🚀 Awakening the JavaSwingThermalBeast..."
# Compile and run the main class
mvn compile exec:java -Dexec.mainClass="com.catino.gpu.JlamaGpuBeast"
