public class for_printreverse_n {
    public static void main(String[] args){

        int n = 789790;

        for(;n > 0;n/=10){
            int lastdight= n % 10; 
            System.out.println(lastdight);
            
        }
        /* by while loop
        while(n > 0){
            int lastdight= n % 10; 
            System.out.println(lastdight);
            n/=10;
        } */
    }
    
}
