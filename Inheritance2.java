import java.util.Scanner;
   class  Person{
 static String name;
void display(String name){
    System.out.println("name:"+name);
}
}
class Student extends Person{
static int rollno;
void displayStudent(int rollno){
    System.out.println("rollno:"+rollno);
}
}
public class Inheritance2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student st=new Student();
        System.out.println("enter the name:");
        String name=sc.nextLine();
        st.display(name);
        System.out.println("enter the roll number");
        int rollno=sc.nextInt();
        st.displayStudent(rollno);
    }
}
