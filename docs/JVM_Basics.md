# JVM Basics

## JDK vs JRE vs JVM

**JDK (Java Development Kit)** is the full toolkit for Java developers. It includes the compiler (`javac`), the JRE, and development tools like a debugger and documentation generator. You need the JDK to write and compile Java programs.

**JRE (Java Runtime Environment)** is a subset of the JDK. It contains everything needed to *run* a Java program — the JVM plus the standard Java class libraries. End users who only want to run Java applications (not develop them) install the JRE.

**JVM (Java Virtual Machine)** is the engine that actually executes Java programs. It reads compiled bytecode files (`.class`) and translates them into machine instructions for the specific operating system and hardware it is running on.

In short: JDK ⊇ JRE ⊇ JVM.

---

## What is Bytecode?

When you run `javac MyProgram.java`, the Java compiler does **not** produce native machine code for any specific CPU. Instead, it produces **bytecode** — a compact, platform-neutral binary format stored in `.class` files.

Bytecode is not readable by your CPU directly. The JVM reads and interprets it (and often compiles hot paths to native code via JIT compilation at runtime). This extra layer is what makes Java portable.

---

## "Write Once, Run Anywhere"

Java's famous motto refers to the fact that you compile your source code to bytecode exactly once. That `.class` file can then be picked up and run on any operating system — Windows, Linux, macOS — as long as a compatible JVM is installed.

Without bytecode, you would have to recompile your program separately for each operating system and processor architecture. With bytecode and the JVM as a universal interpreter, one compilation step is all you need. The JVM acts as an abstraction layer that hides the differences between operating systems from your Java program.
