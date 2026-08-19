class SecondLargest{
    public static void main(String[] args){
        int[] arr={12,35,1,10,34,1};
        int Largest=arr[0];
        int SecondLargest=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>Largest){
                 SecondLargest=Largest;
                 Largest=arr[i];
            }
            else if(arr[i]>SecondLargest){
                SecondLargest=arr[i];

            }
        }
        System.out.println("Largest"+Largest);
        System.out.println("SecondLargest"+SecondLargest);
    }
}