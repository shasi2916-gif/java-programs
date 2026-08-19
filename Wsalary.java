import java.util.Scanner;
class Wsalary{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int days[]=new int[7];
    int total=0;
    int highest=0;
    for(int i=0;i<7;i++){
        System.out.println("day:"+(i+1)+"salary:");
        days[i]=sc.nextInt();
        total+=days[i];
       if(days[i]>highest){
        highest=days[i];
       }


    }

    for(int i=0;i<7;i++){
    System.out.println("days salary:"+(i+1)+":"+days[i]);
    
}
System.out.println("total salary in week:"+total);
System.out.println("highest salary in day:"+highest);
    }
}

