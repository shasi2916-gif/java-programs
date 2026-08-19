import java.util.Scanner;
class Recharge{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of recharges");
        int n=sc.nextInt();
        int recharge[]=new int[n];
        for(int i=0;i<n;i++){
            recharge[i]=sc.nextInt();

        }
        int sum=0;
        int highest=recharge[0];
        int lowest=recharge[0];
    System.out.println("recharge history/n");
    for(int i=0;i<n;i++){
        System.out.println(recharge[i]);
        sum+=recharge[i];
        if(recharge[i]==highest){
            recharge[i]=highest;

        }
        if(recharge[i]==lowest){
            recharge[i]=lowest;
        }
    }
    double avg=(double) sum/n;
    System.out.println("total spent:"+sum);
    System.out.println("higest:"+highest);
    System.out.println("lowest:"+lowest);
    System.out.println("avr:"+avg);

    }
}