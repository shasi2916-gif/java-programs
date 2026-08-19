import java.util.Scanner;
class  Mangement{
    private int employeeid;
    private String name;
    private int salary;

    public Mangement(int employeeid) {
        this.employeeid=employeeid;
        
    }
    public void setName(String name){
        this.name=name;
    }
    public  void setSalary(int salary) {
        this.salary=salary;
        if(salary>0){
            System.out.println("you hava salary:");
        }
        else{
            System.out.println("invlaid");
        }
    }
    public int getSalary(){
        return salary;
    }
    public void display(){
        System.out.println("----employee---");
        System.out.println("employee name:"+name);
        System.out.println("empoyee id:"+employeeid);
        System.out.println("employee salary"+salary);
    }
 

}
public class Employee{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Mangement ma=new Mangement(135);
        System.out.println("enter the name of Empoyee");
        String name=sc.nextLine();
        ma.setName(name);
        System.out.println("enter salary:");
        int salary=sc.nextInt();
        ma.setSalary(salary);
        ma.display();

    }
}