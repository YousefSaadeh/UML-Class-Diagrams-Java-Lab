# UML Class Diagrams to Java — Lab Submission

**Course:** Software Development and Documentation Lab  
**Lab:** Mapping UML Class Diagrams to Java  
**Case study:** Library System  
**Instructor:** Dr. Ala Abuthawabeh

## Overview
This Java project implements the library-system case study and the six exercises in the lab manual: visibility, inheritance, interface realization, aggregation, composition, and reverse engineering.

## Contents
- `src/com/yousef/librarylab/` — Java source files.
- `diagrams/Exercise6_Course_UML.svg` — UML class diagram for Exercise 6.
- `SUBMISSION_NOTES.md` — explanations of the exercise solutions.
- `run-output.txt` — sample output from a successful run.

## Compile and run
Requires Java 17 or newer. Run from the repository root.

**Windows PowerShell**
```powershell
$files = Get-ChildItem -Recurse .\src -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force .\out | Out-Null
javac -d .\out $files
java -cp .\out com.yousef.librarylab.Main
```

**macOS / Linux**
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.yousef.librarylab.Main
```

The project uses only the Java standard library.
