# Setup Instructions

 OpenJDK 25.0.4 LTS (`javac 25.0.4`)

## Install
1. Download a JDK 
2. Verify:
   ```bash
   java -version
   javac -version
   ```

## Hello World
`HelloWorld.java`:
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```
Compile and run:
```bash
javac HelloWorld.java   # produces HelloWorld.class (bytecode)
java HelloWorld         # prints: Hello, World!
```
`javac` turns the source into bytecode; `java` starts the JVM, which loads and runs it.

