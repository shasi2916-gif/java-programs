class Duplicate{
    public static void main(String[] args) {
     int array[]={10,30,10,60,70,10,10};
     System.out.println("dupicate elelments are displayed:");
     for(int i=0;i<array.length;i++)
     {
        for(int j=i+1;j<array.length;j++){
        if(array[i]==array[j]){
         System.out.println(array[i]);

        }
        }
     }   
    }
}