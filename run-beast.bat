@echo off
echo 🚀 Awakening the JavaSwingThermalBeast...
java -Xms512m -Xmx2g -jar target/GPUTempSwing-0.0.1-SNAPSHOT.jar
if %errorlevel% neq 0 (
    echo.
    echo ❌ Error: Make sure you ran 'mvn package' first to create the JAR!
    pause
)
