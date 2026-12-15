import java.util.Scanner;
public class largestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number");
        int a = sc.nextInt();

         System.out.println("Enter the Second number");
         int b = sc.nextInt();

         System.out.println("Enter the third number");
         int c = sc.nextInt();

         if(a >= b && a >= c){
            System.out.println("a is the largest number");
         }
         else if( b >= a && b >= c){
            System.out.println("b is the gretest number");
         }
         else if(a==b || a==c){
            System.out.println("both number are equal");
         }
         else if(b==c){
          System.out.println("both number are equal");
         }
         else {
            System.out.println("c is the gretest number");
         }
         
         sc.close();
    }

}
