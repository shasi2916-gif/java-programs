import java.util.Scanner;
public class Recharg{
public static void main (String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number of recharges");
    int n=sc.nextInt();
    int recharge[]=new int[n];
    int total=0;
    int highest=0;
    
    for(int i=0;i<n;i++){
        System.out.println(" recharge:"+(i+1)+"ammount");
        recharge[i]=sc.nextInt();
        total+=recharge[i];

        
    }

    highest=recharge[0];
    for(int i=0;i<n;i++){
        if(recharge[i]>highest){
            highest=recharge[i];
        }
    }
    System.out.println("total:"+total);
    System.out.println("highest:"+highest);
  
        
    }}
