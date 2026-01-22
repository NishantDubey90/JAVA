// Question 5 : Write a Java program that takes a year from the user and print whether that year is a leap year or not.
import java.util.*;

public class ques5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

    // User input to enter year  
        System.out.println("Enter year to print: ");
        int year = sc.nextInt();

        boolean isLeapYear= false;

        if((year % 4 ==0) && (year % 100 !=0) || (year % 400 ==0)){
            System.out.println(year + "is leap year");
        }
        else{
            System.out.println(year + "is not a leap year");
        }

        }
    }
    
