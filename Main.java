class Student {
    String USN;
    String Name;

        void accept(String usn, String name) {
        USN = usn;
        Name = name;
    }

    
    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

public class Main {
    public static void main(String[] args) {

               Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

       
        s1.accept("1WA25CS009", "ABHI");
        s2.accept("1WA25CS053", "RAVI");
        s3.accept("1WA25AI043", "Priya");

        
        System.out.println("Student Details:");
        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        s3.display();
    }
}