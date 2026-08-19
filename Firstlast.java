import java.util.Scanner;
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the word");
    String str=sc.nextLine();
    if(str.length()>0){
        char first=str.charAt(0);
        char last=str.charAt(str.length()-1);
        System.out.println("first letter:"+first);
        System.out.println("last letter:"+last);

    }
    else{
        System.out.print("inavalid");
    }
}