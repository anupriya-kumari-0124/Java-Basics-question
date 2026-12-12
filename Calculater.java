import java.util.Scanner;

public class Calculater {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double a = sc.nextDouble();

        System.out.println("Enter the Second  number:");
        double b = sc.nextDouble();

        System.out.println("Enter the operator:(+ , - , *, /)");
        char operator = sc.next().charAt(0);


       switch (operator) {
        case '+':
            System.out.println("Result = " + (a+b));
            break;

            case '-':
            System.out.println("Result = " + (a-b));
            break;

            case '*':
            System.out.println("Result = " + (a*b));
            break;

            case '/':
                if(b != 0){
                    System.out.println("Result = " + (a/b));
                }
                else{
                    System.out.println("canot divide by zero");
                }
        
            break;
       
        default:
            break;
       }

sc.close();

    }
}
