import java.util.Scanner;
public class overloading {
    public void Number(int num) {
        if (num > 0) {
            System.out.println(num+ " is Positive");
        } else if (num < 0) {
            System.out.println(num+ " is Negative");
        } else {
            System.out.println(num+ " is Zero");
        }
    }
    
    public void Number(long num) {
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

    public static void main(String[] args) {
        overloading nc=new overloading();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to check: ");
        int num=sc.nextInt();
        long sh =num;
        nc.Number(num);
        nc.Number(sh);
    }
}