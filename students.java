  
public class students
{
public void sleep(int id, String name){
    System.out.println("The student with id: "+id+" & name: "+name);
}
public static void main(String[] args)
{
    students obj=new students();
    obj.sleep(12,"aryan");
}
}