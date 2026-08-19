 import java.util.Scanner;
 class Person{
    String name;
    void displayname(String name){
        System.out.println("Name:"+name);
    }
}
class Employe extends Person{
    int Salary;
    void dispalySalary(int Salary){
        System.out.println("Salary"+Salary);
    }
}
class Manager extends Employe{
     String Deptname;
    void showdepartment(String Deptname){
        System.out.println("Department"+Deptname);
    }
}
public class Inheritane3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Manager man=new Manager();
        System.out.println("Enter name: ");
         String name=sc.nextLine();
          man.displayname(name);
        System.out.println("enter the salary:");
        int Salary=sc.nextInt();
        man.dispalySalary(Salary);
        sc.nextLine();
        System.out.println("enter name of departemnt:");
        
        String Deptname=sc.nextLine();
        man.showdepartment( Deptname);

    }
}