# MCA Java Practical Programs

Beginner-friendly Core Java solutions for the MCA practical-programming question bank.

## Requirements

- JDK 8 or later
- Command Prompt, PowerShell, or a Java-compatible IDE

## Compile and run

From the project root, compile a root-level program and run its main class:

```text
javac Q06_FirstLastDigits.java
java Q06_FirstLastDigits
```

Q12 uses a package and is compiled from the `Q12` folder:

```text
cd Q12
javac Sun/*.java Q12_Satellite.java
java Q12_Satellite
```

Q22 is compiled from its dedicated folder:

```text
cd Q22
javac Q22_Payroll.java
java Q22_Payroll
```

Q18 expects `Myfile.txt` in the project root. Q25 creates `employees.dat` when records are stored; generated data files are ignored by Git.

## Programs

| Question | File/folder | Topic |
|---|---|---|
| Q01 | Pending | Basic Java question — exact statement required |
| Q02 | Pending | Basic Java question — exact statement required |
| Q03 | Pending | Basic Java question — exact statement required |
| Q04 | Pending | Decision-making question — exact statement required |
| Q05 | Pending | Pattern printing — pattern image required |
| Q06 | `Q06_FirstLastDigits.java` | First and last digits of a five-digit number |
| Q07 | `Q07_AtmMenu.java` | ATM menu using `switch` |
| Q08 | Pending | Array operation — exact statement required |
| Q09 | Pending | Array operation — exact statement required |
| Q10 | `Q10_CircleArea.java` | Class, PI constant, and area calculation |
| Q11 | `Q11_StringPalindrome.java` | String palindrome |
| Q12 | `Q12/` | Package `Sun`, imports, and related classes |
| Q13 | `Q13_SwapOverloading.java` | Overloaded swapping methods |
| Q14 | `Q14_InheritanceDemo.java` | Employee–Manager inheritance |
| Q15 | `Q15_LengthConversion.java` | Feet/inches to centimetres |
| Q16 | `Q16_GradeCalculator.java` | Interface, total, percentage, and grade |
| Q17 | `Q17_NoBallException.java` | Custom `NoBallException` |
| Q18 | `Q18_CountStringOccurrences.java` | `FileReader` and `BufferedReader` |
| Q19 | `Q19_BankingThreads.java` | Synchronized deposits and withdrawals |
| Q20 | `Q20_Maximum.java` | Generic `findMaximum` using `Comparable` |
| Q21 | `Q21_StudentCrud.java` | Student CRUD with `ArrayList` |
| Q22 | `Q22/` | Payroll interface and runtime polymorphism |
| Q23 | `Q23_ExceptionHandling.java` | Common exception handling |
| Q24 | `Q24_InvalidLogin.java` | Custom invalid-login exception |
| Q25 | `Q25_EmployeeFileStorage.java` | Employee storage with data streams |

## Concepts covered

Input handling, conditions, loops, arrays, strings, classes, constructors, packages, inheritance, interfaces, overloading, exceptions, file I/O, generics, collections, threads, synchronization, and runtime polymorphism.

## Status

Q06, Q07, and Q10–Q25 are implemented and compile-tested. Q05 remains intentionally pending until its pattern image is supplied. Q01–Q04 and Q08–Q09 require their exact college statements because only topic summaries are available in the current conversation context.

## Future scope

The repository can later add unit tests, stronger input validation, and a Maven or Gradle build while keeping each practical independently executable.
