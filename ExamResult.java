import java.util.Scanner;

enum Result
{
    PASS, FAIL, ABSENT
}

class Student
{
    String USN, name;
    Integer marks;
    Result status;

    Student(String USN, String name, Integer marks)
    {
        this.USN = USN;
        this.name = name;
        this.marks = marks;

        if(marks == -1)
            status = Result.ABSENT;
        else if(marks >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display()
    {
       
        int m = marks;

        System.out.println("\n--- Examination Result ---");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m);
        System.out.println("Result Status: " + status);
    }
}

public class ExamResult
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int m = sc.nextInt();

        // Autoboxing: int converted into Integer
        Integer marks = m;

        Student s = new Student(usn, name, marks);

        s.display();

        sc.close();
    }
}