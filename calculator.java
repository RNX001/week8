
public class calculator
{
    
    public static void add(int a,int b){
    int sum=a+b;
    System.out.println("Sum: "+sum);
    }
    
    public static void sub(int a,int b){
    int diff=a-b;
    System.out.println("difference: "+diff);
    }
    
    public static void mul(int a,int b){
    int product=a*b;
    System.out.println("product: "+product);
    }
    
    public static void div(int a,int b){
    int divide=a/b;
    System.out.println("division: "+divide);
    }
    
    public static void rem(int a,int b){
    int mod=a+b;
    System.out.println("remainder: "+mod);
    }
    
    
public static void main(String[] args){
    calculator obj=new calculator();
    obj.add(2,1);
    obj.sub(2,1);
    obj.mul(2,1);
    obj.div(2,1);
    obj.rem(2,1);
}
}