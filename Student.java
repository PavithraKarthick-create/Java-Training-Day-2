import java.util.Scanner;
public class Student
{
int id;
String name;
float cgpa;
char grade;
String department;    
boolean isAttendingClass(boolean ans)//this is only returns the boolean answer like true or false used in software development
{
return ans;
}
void displayDetails()
{
    System.out.println("Enter your ID:"+id);
    System.out.println("Enter your name:"+name);
    System.out.println("Enter your CGPA:"+cgpa);
    System.out.println("Enter your Grade:"+grade);
    System.out.println("Enter your Department:"+department);
}
}
class ClassObject
{
    public static void main(String args[])
    {
        Student s2=new Student();
        s2.id=101;
        s2.name="Krish";
        s2.cgpa=9.08f;
        s2.grade='S';
        s2.department="AI&DS";
        System.out.println("Attending class:"+s2.isAttendingClass(false));
        s2.displayDetails();
    }
}



