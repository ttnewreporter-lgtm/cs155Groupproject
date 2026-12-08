package studentgrade;

import java.util.Scanner;

public class StudentGradeManagementSystem
{

    // set the maximum students we can store to 50
    static final int MAX_STUDENTS = 50;

    // the name and grade as two matching lists at same position which belongs to the same student
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentGrades = new int[MAX_STUDENTS];

    // how many students have been added so far, set it to 0 at first.
    static int totalStudents = 0;

    // to read what the user types
    static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args)
    {
        System.out.println("Welcome to Student Grade Management System");
        int menuChoice;

        //keep on showing menu until user press exit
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
            case 4:
            case 5:
                // Partner: add the search, average, and highest/lowest features here
                System.out.println("Sorry, this feature isn't ready yet.");
                break;
            case 6:
                System.out.println("Thanks for using the system. Goodbye!");
                break;
            default:
                System.out.println("That's not on the menu. Please pick 1 to 6.");
        }
            
        } while (menuChoice != 6);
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

    // ask until the user types a whole number, so typing letters won't crash the program
   
    static int askForNumber(String question)
    {
        while (true)
        {
            System.out.print(question);
            String typedText = keyboard.nextLine().trim(); // trim removes extra spaces

            try {
                return Integer.parseInt(typedText); // turn the text into a number
            } catch (NumberFormatException error) 
            {
                System.out.println("Oops! Please type a whole number.");
            }
        }
    }
    // ask until the name isn't blank
    static String askForName() 
    {
        while (true) {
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
        // stop if there is no room left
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
        for (int i = 0; i < totalStudents; i++) {
            System.out.println(studentNames[i] + " - " + studentGrades[i]);
        }
    }
}
