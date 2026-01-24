import java.util.*;
public class sumEvenOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of integer");
        int n= sc.nextInt();

        int sumEven = 0;
        int sumOdd = 0;
        
        System.out.println("Enter the numbers");
        for(int i = 0 ;i < n;i++){
            int num = sc.nextInt();

            if(n % 2== 0){
                sumEven += num;
            }
            else{
                sumOdd += num;
            }
        }

        System.out.println("Sum of Even no. is "+sumEven);
        System.out.println("Sum of odd no. is "+sumOdd);

        sc.close();
    }
    
}
