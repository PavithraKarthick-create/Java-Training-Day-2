import java.util.Scanner;
public class Billing 
{
static void generateBill(float p,int q)
{
int a=12;
float subTotal=p*q;
System.out.println("Subtotal:"+subTotal) ;
System.out.println("Percentage of Gst:"+a+"%");
float d=(subTotal*a/100);
System.out.println("Gst of the product is:"+(d+subTotal));
}
public static void main(String args[])   
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a price of the product:");
float p=sc.nextFloat();
System.out.println("\nEnter the Quantity:");
int q=sc.nextInt();
generateBill(p,q);
} 
}
