import java.util.Scanner;
class Student{
  static  String name;
   static String Rollno;
   static int marks;
    
    Student(String name,String Rollno,int marks){
        this.name=name;
        this.Rollno=Rollno;
        this.marks=marks;
    }




void display(){
    System.out.println("Student name:"+name);
    System.out.println("Student Rollnumber:"+Rollno);
    System.out.println("Student marks:"+marks);
}
}
public class Deatils{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
System.out.println("enter the Student name:");
 String name =sc.nextLine();
 System.out.println("enter the student rollnumber:");
 String Rollno=sc.nextLine();
 System.out.println("enter the student marks:");
  int marks=sc.nextInt();

        Student s=new Student(name,Rollno,marks);
       
             s.display();
    }
}
