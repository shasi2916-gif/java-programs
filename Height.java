import java.util.Scanner;
class Height{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number students:");
    int n=sc.nextInt();
    int height[]=new int[n];
    int smallest=0;
    int tallest=0;
    for(int i=0;i<n;i++){
        System.out.println("student:"+(i+1)+":height");
        height[i]=sc.nextInt();
        smallest=height[0];
        tallest=height[0];
        if(height[i]>tallest){
          tallest=height[i];
        }
        if(height[i]<smallest){
            smallest=height[i];
        }
    }
    for(int i=0;i<n;i++){
        System.out.println("student :"+(i+1)+"height"+height[i]);
        
    }
    System.out.println("tallest height in tha class :"+tallest);
    System.out.println("smallest height in the class :"+smallest);
    
    }}
    
