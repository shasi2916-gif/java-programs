import java.util.Scanner;
class Vowelscon{
public static void main(String[] args){

    Scanner sc=new Scanner(System.in);
    System.out.println("enter the word");
    String str=sc.nextLine();
    int vowels=0;
    int consonents=0;
    for (int i=0;i<str.length();i++){
        char ch=Character.toLowerCase(str.charAt(i));
        if(ch>= 'a' && ch<= 'z'){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowels++;
            }
                else{
                    consonents++;

                }

            


        
    }

}
System.out.print("vowels:"+vowels);
System.out.print("consonents:"+consonents);
}
}

