import java.util.Scanner;
class Rating{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of users:");
        int n=sc.nextInt();
        int rating[]=new int[n];
        int highest=0;
        int sum=0;
        for(int i=0;i<n;i++){
            System.out.println("the user rating:"+(i+1)+":");
            rating[i]=sc.nextInt();
            if(rating[i]>highest){
                highest=rating[i];
            }
            sum+=rating[i];
        }
            
            double avg=(double)sum/n;
           

                
            
            System.out.println("highest"+highest);
            System.out.println("avarge"+avg);

        
    }
}