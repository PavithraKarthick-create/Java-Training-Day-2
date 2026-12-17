public class MethodOverloading //it is mechanism it have same function name differciated based on the parameter and data types of parameters.
{
static int add(int a,int b)
{
    return(a+b);
}
static float add(int a,float b)
{
    
    return(a-b);
} 
   
public static void main(String args[])
{
System.out.println("Method 1:"+add(10,20));
System.out.println("Method 2:"+add(40,50));
}
}
