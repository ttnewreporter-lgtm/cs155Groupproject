package studentgrade;

import java.util.Scanner;

public class StudentGradeManagementSystem
{
    // set the maximum students we can store to 50
    static final int MAX_STUDENTS = 50;

    // matching positions in these two arrays belong to the same student
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentGrades = new int[MAX_STUDENTS];

    // how many students have been added so far
    static int totalStudents = 0;

    // to read what the user types
    static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args)
    {
        System.out.println("Welcome to Student Grade Management System");
        int menuChoice;

        // keep showing the menu until the user chooses exit
        do {
            showMenu();
            menuChoice = askForNumber("Enter one of the numbers above as your choice: ");

            switch (menuChoice)
            {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showAllStudents();
                    break;
                case 3:
                    findStudentGrade();
                    break;
                case 4:
                    calculateClassAverage();
                    break;
                case 5:
                    findHighestAndLowestGrades();
                    break;
                case 6:
                    System.out.println("Thanks for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("That's not on the menu. Please pick 1 to 6.");
            }
        } while (menuChoice != 6);

        keyboard.close();
    }

    // display the menu options
    static void showMenu()
    {
        System.out.println();
        System.out.println("1. Add Student and Grade");
        System.out.println("2. Display All Students and Grades");
        System.out.println("3. Find a Student's Grade");
        System.out.println("4. Calculate Class Average");
        System.out.println("5. Find Highest and Lowest Grades");
        System.out.println("6. Exit");
    }

    // ask until the user types a whole number
    static int askForNumber(String question)
    {
        while (true)
        {
            System.out.print(question);
            String typedText = keyboard.nextLine().trim();

            try {
                return Integer.parseInt(typedText);
            } catch (NumberFormatException error)
            {
                System.out.println("Oops! Please type a whole number.");
            }
        }
    }

    // ask until the name isn't blank
    static String askForName()
    {
        while (true)
        {
            System.out.print("Enter student name: ");
            String name = keyboard.nextLine().trim();

            if (!name.isEmpty())
            {
                return name;
            }

            System.out.println("The name can't be blank. Please try again.");
        }
    }

    // ask until the grade is between 0 and 100
    static int askForGrade()
    {
        while (true)
        {
            int grade = askForNumber("Enter student grade: ");

            if (grade >= 0 && grade <= 100)
            {
                return grade;
            }

            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
        }
    }

    // add one student to the next empty spot
    static void addStudent()
    {
        if (totalStudents == MAX_STUDENTS)
        {
            System.out.println("Sorry, the list is full (" + MAX_STUDENTS + " students).");
            return;
        }

        String name = askForName();
        int grade = askForGrade();

        // save both at the same position so they stay matched
        studentNames[totalStudents] = name;
        studentGrades[totalStudents] = grade;
        totalStudents++;

        System.out.println("Got it! " + name + " was added with a grade of " + grade + ".");
    }

    // display every student and their grade
    static void showAllStudents()
    {
        if (totalStudents == 0)
        {
            System.out.println("No students yet. Choose option 1 to add one.");
            return;
        }

        System.out.println("List of Students and Grades:");

        // only loop through the spots that are filled
        for (int i = 0; i < totalStudents; i++)
        {
            System.out.println(studentNames[i] + " - " + studentGrades[i]);
        }
    }

    // search for a name and display every matching student's grade
    static void findStudentGrade()
    {
        if (totalStudents == 0)
        {
            System.out.println("No students yet. Choose option 1 to add one.");
            return;
        }

        String nameToFind = askForName();
        boolean found = false;

        for (int i = 0; i < totalStudents; i++)
        {
            // ignore capital letters when comparing names
            if (studentNames[i].equalsIgnoreCase(nameToFind))
            {
                System.out.println(studentNames[i] + "'s Grade: " + studentGrades[i]);
                found = true;
            }
        }

        if (!found)
        {
            System.out.println("No student found with the name " + nameToFind + ".");
        }
    }

    // add all the grades and divide by the number of students
    static void calculateClassAverage()
    {
        if (totalStudents == 0)
        {
            System.out.println("No students yet. Choose option 1 to add one.");
            return;
        }

        int totalGrades = 0;

        for (int i = 0; i < totalStudents; i++)
        {
            totalGrades += studentGrades[i];
        }

        // use double so the average can include a decimal part
        double average = (double) totalGrades / totalStudents;
        System.out.printf("Class Average: %.2f%n", average);
    }

    // find the highest and lowest grades, including all students who tie
    static void findHighestAndLowestGrades()
    {
        if (totalStudents == 0)
        {
            System.out.println("No students yet. Choose option 1 to add one.");
            return;
        }

        int highestGrade = studentGrades[0];
        int lowestGrade = studentGrades[0];

        for (int i = 1; i < totalStudents; i++)
        {
            if (studentGrades[i] > highestGrade)
            {
                highestGrade = studentGrades[i];
            }

            if (studentGrades[i] < lowestGrade)
            {
                lowestGrade = studentGrades[i];
            }
        }

        // display everyone with the highest grade
        for (int i = 0; i < totalStudents; i++)
        {
            if (studentGrades[i] == highestGrade)
            {
                System.out.println("Highest Grade: " + studentNames[i] + " - " + highestGrade);
            }
        }

        // display everyone with the lowest grade
        for (int i = 0; i < totalStudents; i++)
        {
            if (studentGrades[i] == lowestGrade)
            {
                System.out.println("Lowest Grade: " + studentNames[i] + " - " + lowestGrade);
            }
        }
    }
}
