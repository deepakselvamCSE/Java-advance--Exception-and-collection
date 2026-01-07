package ExceptioncollectionQ4;

import java.util.HashMap;

class StudentGrades {

    // Create HashMap
    HashMap<String, Integer> grades = new HashMap<>();

    // Method to add a new student
    public void addStudent(String name, int grade) {
        grades.put(name, grade);
        System.out.println("Student added successfully.");
    }

    // Method to remove a student
    public void removeStudent(String name) {
        if (grades.containsKey(name)) {
            grades.remove(name);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Method to display a student's grade
    public void displayGrade(String name) {
        if (grades.containsKey(name)) {
            System.out.println(name + "'s Grade: " + grades.get(name));
        } else {
            System.out.println("Student not found.");
        }
    }

    // Main method to test
    public static void main(String[] args) {
        StudentGrades sg = new StudentGrades();

        sg.addStudent("Deepak", 85);
        sg.addStudent("Ravi", 90);

        sg.displayGrade("Deepak");
        sg.removeStudent("Ravi");
        sg.displayGrade("Ravi");
    }
}

