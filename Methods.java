public class Methods 
{
    static void add()//no parameter and no return type
    {
        int a=20,b=10;
        System.out.println("Sum is :" +(a+b));
    }
    static int addition()//no parameter and with retuen type
    {
        int a=100,b=50;
        return (a+b);
    }
    static float difference(int a, int b)//parameter and return type 
    {
        return (a-b);
    }
    static void multiplication(int a,int b,int c)//parameter with no return type
    {
        int d=a*b*c;
        System.out.println("Multiplication of three:"+(d));
    }

    public static void main(String srgs[])
    {
        add();
        System.out.println("With return type:"+addition());
        System.out.println("Difference:"+difference(20, 15));
        multiplication(50, 50, 50);
    }
}
