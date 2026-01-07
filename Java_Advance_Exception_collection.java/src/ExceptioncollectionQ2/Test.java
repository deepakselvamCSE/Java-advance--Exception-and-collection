package ExceptioncollectionQ2;


public class Test {
    public static void main(String[] args) {

        try {
            Voter v1 = new Voter(1, "Deepak", 23);
            v1.display();
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}