class Sandglass{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int f=1;f<=5-i+1;f++){
            System.out.print("*");
            }
            System.out.println();
        }
          for(int c=2;c<=5;c++){
         for(int d=1;d<=5-c;d++){
            System.out.print(" ");
         } 
         for(int e=1;e<=c;e++){
            System.out.print("*");
         }  
         System.out.println();
        }
      
    }
}