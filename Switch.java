import java.util.Scanner;
public class Switch 
{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a day");
    String day=sc.next();
    switch(day)
    {
        case "Monday":
        System.out.println("That is first day of week");
        break;
        case "Tuesday":
        System.out.println("That is second day");
        break;
        case "Wednesday":
        System.out.println("That is third day");
        break;
        case "Thursaday":
        System.out.println("That is fourth day");
        break;
        case "Friday":
        System.out.println("That is Fivth day");
        break;
        default:
        System.out.println("That is over the week days");
        break;
    }
}    
}
