import java.util.Scanner;
class Temperature{
    public  static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int temp[]=new int[30];
        int max=0;
        int min=0;
        int hottest=1;
        int lowest=1;
        int sum=0;
        for(int i=0;i<30;i++){
            System.out.println("enter day:"+(i+1)+"temprature");
            temp[i]=sc.nextInt();
        }
           
            max=temp[0];
            min=temp[0];
        
        for(int i=0;i<30;i++){
            sum=+temp[i];
            if(temp[i]>max){
                max=temp[i];
                hottest=i+1;
            }
            if(temp[i]<min){
                min=temp[i];
                lowest=i+1;
            }
        }
            double avg=(double) sum/30;
            System.out.println("sum:"+sum);
            System.out.println("hottestday:"+hottest);
            System.out.println("lowestday temparatue:"+lowest);
            System.out.println("avg:"+avg);
    }
}
