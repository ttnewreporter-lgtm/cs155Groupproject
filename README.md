# cs155Groupproject
# Student Grade Management System

CS155 group project using Java and one-dimensional arrays.

## Group members

- Sampurna Lamichhane
- Noel Carter

## Project description

This menu-driven program stores up to 50 student names and grades using two matching one-dimensional arrays. Users can add students, display all records, search for a student's grade, calculate the class average, and find the highest and lowest grades, including ties. Grades must be whole numbers from 0 to 100.

## Compile and run

Install a Java Development Kit (JDK) and make sure `java` and `javac` are available in your terminal.

For the current repository layout, open a terminal in the repository folder containing `StudentGradeManagementSystem.java` and run:

```sh
javac -d . StudentGradeManagementSystem.java
java studentgrade.StudentGradeManagementSystem
```

The `-d .` option creates the `studentgrade` folder for the compiled class, matching the `package studentgrade;` declaration. Run the program from the repository folder.

To run the source directly through VS Code, place the Java source file in a `studentgrade` folder so its location matches its package. For that source layout, compile from the repository folder using:

```sh
javac -d . studentgrade/StudentGradeManagementSystem.java
java studentgrade.StudentGradeManagementSystem
```

## Menu options

1. Add Student and Grade
2. Display All Students and Grades
3. Find a Student's Grade
4. Calculate Class Average
5. Find Highest and Lowest Grades
6. Exit

Data is stored in memory for the current run. It is not saved after the program exits.

## Individual contributions

- **Sampurna Lamichhane:** Set up the arrays, added student entry and list display, checked grades from 0 to 100, and created the menu with input checking.
- **Noel Carter:** Added student grade search, class average calculation, highest and lowest grade results including ties, connected menu options 3, 4, and 5, and added closing the Scanner when exiting.

## Repository

[View the project on GitHub](https://github.com/ttnewreporter-lgtm/cs155Groupproject)
