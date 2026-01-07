package StudentMgmentSystem;

public class Main {
    public static void main(String[] args) {

        try {
            Student s1 = new Student(101, "Deepak", 20, "Computer Science");
            s1.display();
        }
        catch (AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}

