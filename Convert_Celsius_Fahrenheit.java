import java.util.*;
public class Convert_Celsius_Fahrenheit {
    public static void main (String args[]){

    
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the temperature in Celsius:");
    double Celsius = sc.nextDouble();

double fahrenheit = (Celsius * 9/5) +32;
System.out.println("Temperatue in Faherhient :" + fahrenheit);
sc.close();
}

}
