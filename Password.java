import java.util.Random;

class Password{
     static String Generate(){
        String chars="ABCDEFGHIJKLMOPQRSUVWXYZabcsdefghijklmnopquvwxyz1234567890";
        Random random=new Random();
        String password="";
        for(int i=0;i<=8;i++){
       

        int index=random.nextInt(chars.length());
        password=password+chars.charAt(index);
        }
        return password;
        
        
     }
        static void checkStrength(String password){
            if(password.length()>=8){
                System.out.println("password strenth:strong");

            }
            else if(password.length()>=6){
                System.out.println("password strenth is:medium");
            }
            else{
                System.out.println("password strenth is week:");
            }

        }
        public static void main(String[] args){
            String password=Generate();
            System.out.println("genarate password:"+password);
            checkStrength(password);
        }

     }
