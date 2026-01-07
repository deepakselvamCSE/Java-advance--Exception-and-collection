package StudentMgmentSystem;

public class Student {
	
	int rollNo;
	String name ;
	int age;
	String course;
	
	public Student(int rollNo, String name, int age, String course)
            throws AgeNotWithinRangeException, NameNotValidException {
	
	if(age < 15 || age > 25) {
		 throw new AgeNotWithinRangeException(
                 "Age is not within the range of 15 to 21");
	}
	 if (!name.matches("[a-zA-Z ]+")) {
         throw new NameNotValidException(
                 "Name contains numbers or special characters");
     }

     this.rollNo = rollNo;
     this.name = name;
     this.age = age;
     this.course = course;
 }

 // Display student details
 public void display() {
     System.out.println("Roll No : " + rollNo);
     System.out.println("Name    : " + name);
     System.out.println("Age     : " + age);
     System.out.println("Course  : " + course);
 }
}