class Logicquestion4{
    public static void main(String[] args) {
        int[] arr={1,3,4,2,2};
        int n=arr.length;
        int duplicate=0;
        for(int i=1;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                duplicate=arr[i];
                System.out.println("duplicate:"+duplicate);
                }
            
            else{
                System.out.println("there is no duplicate");
            }
        }

        }
    }
}