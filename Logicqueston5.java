class Logicqueston5{
    public static void main(String[] args){
        int[] arr={1,2,3,2,1 };
        int left=0;
        int right=arr.length-1;
        while(left<right){
            if(arr[left]!=arr[right]){
        System.out.println("it is not a palindrome");
            }
            
            else {
                System.out.println("it is apalindrome");
            }
        left++;
        right--;
            
        }
        
    }
}