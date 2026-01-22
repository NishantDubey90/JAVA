/* Keep Entering number until use enter multiple of 10 */
import java.util.*;

public class Multiof10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        while(true){
            System.out.println("Enter the number: ");
            int i = sc.nextInt();
            if(i % 10 == 0){
                break;
            }
        }
    }
    
}
