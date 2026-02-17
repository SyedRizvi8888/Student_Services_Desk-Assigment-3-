// This program creates a list of students and allows the user to 
// lookup information about a student given the ID number.
// This is meant to loosely simulate what happens at the Student
// Services desk (Kodiak Corner here at Cascadia College).
//
// In real life when a student scans their Student ID card
// the computer reads their Student ID Number from the bar code
// The computer then looks up the information about the student
// and allows the employee to look and and modify the information.
// Syed Rizvi 
// Assigment 3

import java.util.*;
import java.util.Map.Entry;

public class Student_Services_Desk {

    private static int nextSID = 22; // must be greater than any of the Students' IDs that we pre-load

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        Map<Integer, Student> studentInfo = new TreeMap<Integer, Student>();
        studentInfo.put(21, new Student(21, "Zog", "TheDestroyer",
                new ArrayList<String>(List.of("BIT 143", "MATH 411", "ENG 120"))));
        studentInfo.put(20,
                new Student(20, "Mary", "Sue", new ArrayList<String>(List.of("BIT 142", "MATH 142", "ENG 100"))));
        studentInfo.put(1,
                new Student(1, "Joe", "Bloggs", new ArrayList<String>(List.of("BIT 115", "MATH 141", "ENG 101"))));

        char choice = 'L'; // anything but 'q' is fine
        while (choice != 'q') {
            // Start of the program
            System.out.println("\nWhat would you like to do next? ");
            System.out.println("F - Find a specific student");
            System.out.println("L - List all the students (for debugging purposes)");
            System.out.println("A - Add a new student");
            System.out.println("D - Delete an existing student");
            System.out.println("M - Modify an existing student");
            System.out.println("Q - Quit (exit) the program");
            System.out.print("What is your choice?\n(type in the letter & then the enter/return key) ");
            choice = keyboard.nextLine().trim().toLowerCase().charAt(0);
            System.out.println();

            switch (choice) {
                case 'f':
                // Finds the student based on Integer number give by the map
                    System.out.println("Find a student (based on their ID number):\n");
                    System.out.print("What is the ID number of the student to find? ");
                    int ID = keyboard.nextInt();
                    keyboard.nextLine();
                    if (studentInfo.containsKey(ID)) {
                        Student s = studentInfo.get(ID);
                        System.out.printf("%s, %s (SID=%d)\nClasses:\n", s.getLastName(), s.getFirstName(), s.getSID());
                        // Uses a for loop to prints out all the classes 
                        for (String clas : s.getClasses()) {
                            System.out.println("\t" + clas);
                        }
                    } else {
                        System.out.println("Didn't find a student with ID # " + ID);
                    }
                    break;

                case 'l':
                // Shows a list of all the current students
                    System.out.println("The following students are registered:");
                    for (Entry<Integer, Student> entry : studentInfo.entrySet()) {
                        Student s = entry.getValue();
                        System.out.printf("{ SID='%d', firstName='%s', lastName='%s', classes='%s'}   \n",
                                s.getSID(), s.getFirstName(), s.getLastName(), s.getClasses());
                    }
                    System.out.println();
                    break;

                case 'a':
                // Adds a student to the list
                    System.out.println("Adding a new student\n");
                    System.out.println("Please provide the following information:");
                    System.out.print("Student's first name? ");
                    String firstName = keyboard.nextLine();
                    System.out.print("Student's last name? ");
                    String lastName = keyboard.nextLine();
                    List<String> classes = new LinkedList<String>();
                    System.out.println("Type the name of class, or leave empty to stop.  Press enter/return regardless");
                    String curent_class = keyboard.nextLine();
                    while (!curent_class.equals("")) {
                        classes.add(curent_class);
                        System.out.println("Type the name of class, or leave empty to stop.  Press enter/return regardless");
                        curent_class = keyboard.nextLine();
                    }
                    nextSID++;
                    Student newStudent = new Student(nextSID, firstName, lastName, classes);
                    studentInfo.put(nextSID, newStudent);
                    System.out.printf(newStudent + "\n");
                    break;

                case 'd':
                // used for deleting students
                    System.out.println("Deleting an existing student\n");
                    System.out.print("What is the ID number of the student to delete? ");
                    ID = keyboard.nextInt();
                    keyboard.nextLine();
                    if (studentInfo.containsKey(ID)) {
                        studentInfo.remove(ID);
                        System.out.println("Student account found and removed from the system!");
                    } else {
                        System.out.println("Didn't find a student with ID # " + ID);
                    }
                    break;

                case 'm':
                    System.out.println("Modifying an existing student\n");
                    System.out.print("What is the ID number of the student to modify? ");
                    ID = keyboard.nextInt();
                    keyboard.nextLine();
                    if (studentInfo.containsKey(ID)) {
                        Student s = studentInfo.get(ID);
                        System.out.println("Student account found!");
                        System.out.println("For each of the following type in the new info or leave empty to keep the existing info.  Press ");
                        System.out.println("enter/return in both cases.");

                        System.out.print("Student's first name: " + s.getFirstName() + " New first name? ");
                        firstName = keyboard.nextLine();
                        if (!firstName.equals("")) {
                            s.setFirstName(firstName);
                        }

                        System.out.print("Student's last name: " + s.getLastName() + " New last name? ");
                        lastName = keyboard.nextLine();
                        if (!lastName.equals("")) {
                            s.setLastName(lastName);
                        }

                        System.out.println("Updating class list");
                        System.out.println("Here are the current classes: " + s.getClasses());
                        System.out.println("This program will go through all the current classes.");
                        System.out.println("For each class it will print the name of the class and then ask you if you'd like to delete or keep it.");

                        ArrayList<String> upDate = new ArrayList<>();
                        for (String className : s.getClasses()) {
                            System.out.println(className);
                            System.out.println("Type d<enter/return> to remove, or just <enter/return> to keep");
                            String csChoice = keyboard.nextLine().trim().toLowerCase();
                            if (!csChoice.equals("d")) {
                                upDate.add(className);
                                System.out.println("Keeping " + className + "\n");
                            } else {
                                System.out.println("Removing " + className + "\n");
                            }
                        }

                        System.out.println("Type the name of the class you'd like to add, or leave empty to stop.  Press enter/return regardless");
                        String newClass = keyboard.nextLine();
                        // For loop so when its empty it won't add a class
                        while (!newClass.equals("")) {
                            upDate.add(newClass);
                            newClass = keyboard.nextLine();
                        }
                        // If the student leaves its empty is will stop and than  add all from the new classes
                        s.getClasses().clear();
                        s.getClasses().addAll(upDate);
                        System.out.println("Here's the student's new, updated info: " + s);
                    } else {
                        System.out.println("Didn't find a student with ID # " + ID);
                    }
                    break;
            }
        }
    }
}
