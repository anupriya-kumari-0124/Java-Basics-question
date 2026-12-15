import java.util.Scanner;

public class SimpleIntrest {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the princpal:");
    double princpal = sc.nextDouble();

    System.out.println("Enter the Rate");
    double rate = sc.nextDouble();

    System.out.println("Enter the time");
    double time = sc.nextDouble();

    double SI = (princpal*rate*time) / 100;

    System.out.println("The Simple Intrest is:" + SI);

}
    
}
