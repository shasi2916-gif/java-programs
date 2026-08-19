import java.util.Scanner;
class Words{
    static double calculateWpm(double words,double time){
        return words/time;
    }
    static void display(double Wpm){
        if(Wpm<20){
            System.out.println("begginer");
        }
        else if(Wpm<=40){
            System.out.println("its avarage");
        }
        else if(Wpm<=60){
            System.out.println("good ");
        }
        else{
            System.out.println("exllent bro😘");
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of word");
        double words=sc.nextInt();
        System.out.println("enter the minutes:");
        double time=sc.nextInt();
        double Wpm=calculateWpm(words, time);
        display(Wpm);
    }
}