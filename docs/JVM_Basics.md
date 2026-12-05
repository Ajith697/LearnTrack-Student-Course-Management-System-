# JVM Basics

## JDK, JRE, JVM
- **JVM (Java Virtual Machine):** the program that runs Java bytecode. It loads classes, verifies them, and executes them on your actual hardware.
- **JRE (Java Runtime Environment):** the JVM plus the standard class libraries (`java.util`, `java.io`, ...) needed to *run* Java programs.
- **JDK (Java Development Kit):** the JRE plus developer tools such as `javac` (compiler), `jar` and `javadoc`. You need the JDK to *write and compile* Java.

JDK ⊃ JRE ⊃ JVM.

## Bytecode
When you compile a .java file, javac does not produce machine code. It produces **bytecode** in a `.class` file: a compact, platform-neutral instruction set that only the JVM understands.

## Write Once, Run Anywhere
Because the compiled bytecode is the same on every platform, you compile once and the same `.class` files can run on Windows, macOS or Linux.

Each operating system has its own JVM that translates bytecode into native instructions. The program doesn't change. Only the JVM underneath does.
