# Setup Instructions

## JDK Version Used

This project was built with **Java 17 (LTS)**. Any version ≥ 17 will work fine.

To verify your Java version:
```bash
java -version
javac -version
```

Expected output (example):
```
java version "17.0.x" ...
javac 17.0.x
```

---

## How to Compile

From the project root directory:

```bash
# macOS / Linux
javac -d out src/com/airtribe/learntrack/**/*.java

# Windows (PowerShell)
Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Out-File sources.txt
javac -d out @sources.txt
```

Or with a flat find command:
```bash
find src -name "*.java" | xargs javac -d out
```

---

## How to Run

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

---

## Hello World Verification

After installing the JDK, create `Hello.java`:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:
```bash
javac Hello.java
java Hello
# Output: Hello, World!
```

This confirms your JDK is correctly installed and your PATH is set up.
