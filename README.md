# Java Projects

A collection of Java programming exercises, classroom activities, OOP examples,
CodeChum practice programs, and exam projects. The repository is organized by
topic so that each example can be studied and run independently where
applicable.

## Contents

- [`helloworld.java`](./helloworld.java) - A basic Java program and starting
  point for testing the JDK.
- [`Activities/`](./Activities/) - Introductory programming exercises,
  calculations, control flow, collections, methods, and simple OOP.
- [`Codechum/`](./Codechum/) - Practice problems and object-oriented examples,
  including constructors, inheritance, exceptions, lists, polymorphism, and
  sets.
- [`Exams/`](./Exams/) - Exam activities and review projects, organized into
  preliminary, midterm, final, and review sections.
- [`OOP/`](./OOP/) - Focused examples covering abstract classes, arrays,
  constructors, encapsulation, exception handling, inheritance, interfaces,
  methods, multiple inheritance patterns, and polymorphism.
- [`Works/`](./Works/) - Additional practice programs and experiments.

The repository currently contains more than 250 `.java` source files. Most
files are small exercises with their own `main` method; some examples require
compiling several related source files together.

## Requirements

- A Java Development Kit (JDK) installed and available on your `PATH`
- A terminal or IDE capable of compiling and running Java programs

Check that Java is available:

```powershell
java -version
javac -version
```

## Running an example

There is no Maven or Gradle build file. Compile and run an example from the
directory containing its source file:

```powershell
cd Activities
javac Calculator.java Arithmetic.java
java Calculator
```

For a standalone source file:

```powershell
cd ..
javac helloworld.java
java helloworld
```

If an example uses a package declaration, compile it from the repository root
and use its fully qualified class name. For example:

```powershell
javac Codechum\Customer.java Codechum\CustomerMain.java
java Codechum.CustomerMain
```

Some folders contain multiple related classes. When compilation reports a
missing class, include the related `.java` files in the same `javac` command.
The source file name and public class name must match exactly, including
capitalization.

## Working with the examples

1. Browse the topic folders and choose a source file with a `main` method.
2. Read the source and identify any companion classes it uses.
3. Compile the required source files.
4. Run the resulting class and follow the prompts, if the program is
   interactive.
5. Modify a copy or create a new exercise to experiment with the concepts.

Generated `.class` files are build artifacts and do not need to be committed.
To remove compiled classes from the repository after experimenting:

```powershell
Get-ChildItem -Recurse -Filter *.class | Remove-Item
```

## Status

This is a practice and learning repository. The examples vary in style and
complexity, and are intentionally kept as separate exercises rather than
being combined into one production application.
