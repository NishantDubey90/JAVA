import java.util.*;

public class while_sumofn{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The value of n: "+n);
        int sum = 0;
        int i = 1;

        while(i <= n){
            sum += i; // sum=sum+i = sum+=i
            i++;
        }
        System.out.println("sum is : "+sum);

    }
}