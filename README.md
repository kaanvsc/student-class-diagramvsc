# Student Class Diagram

Java implementation of the student class diagram.

## Class Diagram

```mermaid
classDiagram
    direction LR
    Person <|-- Student
    Student "*" -- "*" Course

    class Person {
        -String name
        -int id
        +getName() String
        +getId() int
    }
    class Student {
        -String studentNo
        -List~Course~ enrolledCourses
        +enroll(Course)
        +drop(Course)
        +setGrade(Course, double)
        +calculateGPA() double
    }
    class Course {
        -String code
        -String title
        -int credits
        +getCode() String
        +getTitle() String
        +getCredits() int
    }
```


## Classes
- `Person` (name, id): base class
- `Student` extends `Person` (studentNo, enrolledCourses, grades): `enroll()`, `drop()`, `setGrade()`, `calculateGPA()`
- `Course` (code, title, credits)
- `Main`: demo program

## Relationships
- `Student` inherits from `Person`
- `Student` and `Course` have a many-to-many association

## Run
```
javac *.java
java Main
```

## Tests
- `StudentTest.java`: JUnit 5 test cases for the `Student` class (enroll, drop, setGrade, calculateGPA)
- Requires JUnit 5 to run (it cannot be compiled with plain `javac *.java`)
- Three tests are marked `@Disabled` because they document known defects (no grade range validation, `enroll(null)`, no `equals()` in `Course`)
