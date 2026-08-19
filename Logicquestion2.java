class Logicquestion{
    public static void main(String[] args){
        int[] arr={0,1,3};
        int n=arr.length;
        int actualsum=0;
        int expectednumber=n*(n+1)/2;
        for(int num:arr){
             actualsum+=num;

        }
        int missingnumber=expectednumber-actualsum;
        System.out.println("missing number:"+missingnumber);

    }
}