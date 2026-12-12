import java.util.Scanner;

public class GradeMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the marks");
        int marks = sc.nextInt();

        if(marks < 0 || marks > 100){
            System.out.println("Invalid marks");
        }
        else if(marks >= 90 ){
            System.out.println("You have got A grade");
        }
        else if(marks >= 80){
            System.out.println("you have got B grade");
        }
        else if(marks >= 70){
            System.out.println("you have got C grade");
        }
        else if(marks >= 60){
            System.out.println("you have got D grade");
        }
        else {
            System.out.println("fail");
        }
sc.close();

    }
}
