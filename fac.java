
public class fac
{
public static void dis(int num){
    int factor=1;
    for(int i=1;i<=num;i++){
    factor *=i;
    }
    System.out.println("Factorial of " + num + " is: " + factor);
}
}