import java.util.*;

public class while1ton {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The value of n is : "+n );
        int counter = 1;
        

        while(counter <= n){
            System.out.println(counter);
            counter++;
        }
    }
}