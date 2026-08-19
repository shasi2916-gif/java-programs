import java.util.Scanner;
class Adult{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of students ");
        int n=sc.nextInt();
        int age[]=new int[n];
       
       for(int i=0;i<n;i++){
        System.out.println("persons:"+(i+1)+":age:");
        age[i]=sc.nextInt();
       }

         int adults=0;
        int childs=0;
        for(int i=0;i<n;i++){

        
        if(age[i]>=18){
            adults++;
        }
        else {
           childs++;
        
       }
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("age:"+(i+1)+":");

        }
        System.out.println("adults:"+adults);
        System.out.println("chidk"+childs);




        
       
    }
}