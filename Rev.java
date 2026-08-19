import java.util.Scanner;
class Rev{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the word:");
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            System.out.println(str.charAt(i));
            
        }

    }
}
