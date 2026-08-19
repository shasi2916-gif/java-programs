import java.util.Scanner;
class Mark{
    private String name;
    private int marks[]=new int[6];

    Mark (String name){
    this.name=name;
    }
    public void setMarks(){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the marks:");
    for(int i=0;i<marks.length;i++){
        System.out.println("subject:"+(i+1)+":marks:");
        int mark=sc.nextInt();
        if(mark>=0 && mark<=100){
            marks[i]=mark;

        }
        else{
        
            System.out.println("invalid marks");
            i--;
        }


    }

    
    }
    public int[] getmarks(){
        return   marks;
    }
    public int totalmark(){
        int total=0;

        for(int mark:marks){
            total+=mark;
        }
        return total;
    }
    public double percentage(){
        return (double) totalmark()/marks.length;
    }
    public void display(){
        System.out.println("student name:"+name);
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("totalmarks:"+totalmark());
        System.out.println("percntage:"+percentage()+"%");
        if(percentage()>=90){
            System.out.println("grade A+");
        }
        else if(percentage()>=80){
            System.out.println("grade A ");
        }
        else if(percentage()>=70){
            System.out.println("grade B");
        }
        else if(percentage()>=60){
            System.out.println("grade c");
        }
        else if(percentage()>=50){
            System.out.println("grade D");
        }
        else if(percentage()>=35){
            System.out.println("grade E");
        }
        else 
        {
            System.out.println("fail");
        }
    }


}
public class Studentmarks{
    public static void main(String[] args){
        Mark mk=new Mark("shasi");
        mk.setMarks();
        mk.getmarks();
        mk.totalmark();
        mk.percentage();
        mk.display();
        
        
    }


}