import java.util.Scanner;
class Attendece{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of students:");
        int n=sc.nextInt();
        int present=1;
        int absent=0;
        int attendence[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("students:"+(i+1)+"atteendece(present=1,absent=0)");
            attendence[i]=sc.nextInt();
            if(attendence[i]==1){
                present++;

            }
            else if(attendence[i]==0){
                absent++;
            }
            else {
                System.out.println("invalid chioce:");
            }
 }
 System.out.println("attendece report:");
 for(int i=0;i<n;i++){
    if(attendence[i]==1){
        System.out.println("student:"+(i+1)+":present=1");
    }
        else if(attendence[i]==0){
            System.out.println("student:"+(i+1)+":absent=0");
        }
            
        
    }
    System.out.println("present:"+present);
    System.out.println("absent:"+absent);
 }
    }

           