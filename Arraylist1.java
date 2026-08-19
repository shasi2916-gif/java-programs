
import java.util.ArrayList;
class Arraylist1{
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>();
        
        list.add("aPPle");
        list.add("banana");
        list.add("orange");
        for(int i=0;i<list.size();i++){

        System.out.println(list.get(i));
        }
         if(list.contains("aPPle")){
            System.out.println("it is a list");

         }
         else{
            System.out.println("it is not a list");
         }
         list.remove("banana");
         for(int i=0;i<list.size();i++){
            System.out.println("Fruits:"+list.get(i));
         }
         
        
        

    }
}