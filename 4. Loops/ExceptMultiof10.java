/*Display all numbers entered by the user except multiple of 10 */

import java.util.*;
public class ExceptMultiof10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("Enter the number: ");
            int i = sc.nextInt();
            if(i % 10 == 0){
                continue;
            }
            System.out.println("the number is: "+i);
        }
        /* by do while     
        do{
        System.out.println("Enter the number: ");
        int i = sc.nextInt();
        if(i%10==0){
            continue;
        }
        System.out.println("the number is: "+i);

       }while(true); */
    }
}

