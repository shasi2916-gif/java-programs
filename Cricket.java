import java.util.Scanner;
class Cricket{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the overs");
        int overs=sc.nextInt();
        System.out.println("enter the runs");
        int runs=sc.nextInt();
        System.out.println("no of wickets");
        int wickets=sc.nextInt();
        double runrate=runs/overs;
        System.out.println("current score:"+runs+"/"+wickets);
        System.out.println("overs:"+overs);
        System.out.println("runrate:"+runrate);

        if (runrate>8){
            System.out.println("exllent");
        }
        else if(runrate==6 && runrate==8){
            System.out.println("good");
        }
        else 
        System.out.println("poor");
    }
}