package ExceptioncollectionQ2;

public class Voter{
	int voterId;
    String name;
    int age;

    // Parameterized Constructor
    public Voter(int voterId, String name, int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("invalid age for voter");
        }

        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Voter ID : " + voterId);
        System.out.println("Name     : " + name);
        System.out.println("Age      : " + age);
    }
	
}