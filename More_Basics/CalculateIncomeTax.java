import java.util.Scanner;

public class CalculateIncomeTax {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income");
        int income = sc.nextInt();
        int tax =0;

        if(income < 50000){
            tax = 0;

        }
        else if(income >= 50000 && income < 100000){
            tax = (int)(income*0.2);
        }

        else{
            tax = (int)(income*0.3);{
                System.out.print("your tax is :"+ tax);
            }
        }


    }
}
