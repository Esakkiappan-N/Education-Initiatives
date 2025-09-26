# 📘 Design Patterns Demo (Java)

## 🔹 Project Overview
This project demonstrates **six different software design patterns** implemented in **Java**.  
It is built as a **Maven console application** with a **menu-driven CLI**.  

Patterns covered:  
- **Behavioral Patterns**  
  1. Observer Pattern  
  2. Strategy Pattern  

- **Creational Patterns**  
  3. Factory Pattern  
  4. Builder Pattern  

- **Structural Patterns**  
  5. Adapter Pattern  
  6. Composite Pattern  

---

## 🔹 Requirements
- Java 17+ (JDK)  
- Apache Maven 3.6+  

---

## 🔹 Build & Run Instructions

1. **Unzip the project**
   ```bash
   unzip design-patterns-demo.zip -d design-patterns-demo
   cd design-patterns-demo
   ```

2. **Build with Maven**
   ```bash
   mvn clean package
   ```

3. **Run the program**
   ```bash
   java -cp target/design-patterns-demo-1.0-SNAPSHOT.jar com.example.designpatterns.Main
   ```

---

## 🔹 Usage (Input & Output)

Once started, the program waits for **commands**:  

### Available Commands
```
help        → Show available commands
observer    → Run Observer pattern demo
strategy    → Run Strategy pattern demo
factory     → Run Factory pattern demo
builder     → Run Builder pattern demo
adapter     → Run Adapter pattern demo
composite   → Run Composite pattern demo
exit        → Exit the program
```

### Example Run
```bash
> help
Available commands:
- help
- observer
- strategy
- factory
- builder
- adapter
- composite
- exit
```

```bash
> observer
[Observer] NewsAgency: New news published -> "Breaking News: Observer Pattern Demo!"
[Observer] NewsChannel received update: Breaking News: Observer Pattern Demo!
[Observer] MobileApp received update: Breaking News: Observer Pattern Demo!
```

```bash
> factory
[Factory] Created a Car -> Driving a car...
[Factory] Created a Bike -> Riding a bike...
```

```bash
> exit
Exiting application... Goodbye!
```

---

## 🔹 Project Structure
```
src/main/java/com/example/designpatterns/
│
├── behavioral/
│   ├── observer/...
│   └── strategy/...
│
├── creational/
│   ├── factory/...
│   └── builder/...
│
├── structural/
│   ├── adapter/...
│   └── composite/...
│
└── Main.java
```

- **Each design pattern** is kept in its own package.  
- **Main.java** = entry point with menu system.  
- Code follows **SOLID principles**, **logging**, and **exception handling**.  

---

## 🔹 Why These Patterns?
- **Observer** → decouples subject from observers (news updates).  
- **Strategy** → interchangeable algorithms (sorting strategies).  
- **Factory** → centralized object creation (vehicles).  
- **Builder** → step-by-step object creation (computer config).  
- **Adapter** → compatibility layer (media player).  
- **Composite** → tree structure for files/folders.  

---

## 🔹 How to Push to GitHub
```bash
git init
git add .
git commit -m "Design Patterns Demo - Java"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/design-patterns-demo.git
git push -u origin main
```
