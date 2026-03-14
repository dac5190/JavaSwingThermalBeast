# JavaSwingThermalBeast
A lightweight, event-driven hardware diagnostic tool built on the bleeding edge of Java 25.

## 🤖 AI Warning
Warning: This was 100% generated with Gemini AI, after I was able to read through the Threading chapter in *Java: The Complete Reference, 13th Edition* by Schildt.

## 🛠️ Setup Instructions
This is a Maven-managed project created in Linux Mint via Eclipse for Java 25. 

1. **Clone the beast.**
2. **Import to IDE:** Fire up Eclipse (or your preferred IDE) and ensure it supports Java 25. 
3. **Update Maven:** Right-click on the project -> Maven -> "Update Project". 
4. **Run:** Right-click on the project name -> Run As -> Java Application.

## 🚀 Running via Terminal

### Development Mode (linux)
To run directly from fat jar:
```bash
chmod +x run_beast.sh
./run_beast.sh
# OR
java -jar target/GPUTempSwing-0.0.1-SNAPSHOT.jar

### Development Mode (Windows)
Terminal or CMD:
run-beast.bat
:: OR
java -jar target\GPUTempSwing-0.0.1-SNAPSHOT.jar