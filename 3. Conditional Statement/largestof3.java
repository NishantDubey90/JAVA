public class largestof3 {
    public static void main(String[]args){

        int A= 1;
        int B= 2;
        int C= 3;

        if((A>=B) && (A>=C)){
            System.out.println("A is largest");
        }
        else if(B>=C){
            System.out.println("B is largest");
        }
        else{
            System.out.println("C is largest");
        }
    }
    
}
