import java.util.Scanner;
class Warter{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String days[]={"monday","tuesday","wnesday","thursday","friday","sturday","sunday"};
        int water[]=new int[7];
       int  total=0;
        System.out.println("enter the water in liters:");
        for(int i=0;i<7;i++){
            System.out.println("days:"+days[i]);
            water[i]=sc.nextInt();
            total+=water[i];
            }
            int highest=water[0];
            int lowest=water[0];
            for(int i=0;i<7;i++){
                if(water[i]>highest){
                    highest=water[i];
                }
                if(water[i]<lowest){
                    lowest=water[i];
                }

            }
            double avg=(double) total/7;
            System.out.println("water in take:");
            for(int i=0;i<7;i++){
                System.out.println(days[i]+""+water[i]+"in leters");
                System.out.println("avegare:"+avg);
                System.out.println("highest="+highest);
                System.out.println("lowest="+lowest);

                
                }
                
                }
                
                       }
    