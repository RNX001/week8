import java.util.Scanner;
public class nuktiplication
{
public void mul(int a, int b){
a=a*b;
System.out.println("The multiplication of the numbers are: "+ a);
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Input the value of a");
int a=sc.nextInt();
System.out.println("Input the value of b");
int b=sc.nextInt();
nuktiplication shyam =new nuktiplication();
shyam.mul(a,b);
}
}