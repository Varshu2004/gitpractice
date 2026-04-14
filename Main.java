import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("No of Subjects:");
        int n = sc.nextInt();

        int sum = 0;

        System.out.println("Enter Marks:");
        for (int i = 1; i <= n; i++) {
            int mark = sc.nextInt();
            sum += mark;
        }

        int avg = sum / n;
        if (avg > 90 && avg <= 100) {
            System.out.println("Grade : A");
        } 
        else if (avg > 70 && avg <= 90) {
            System.out.println("Grade : B");
        } 
        else if (avg > 50 && avg <= 70) {
            System.out.println("Grade : C");
        } 
        else if (avg > 30 && avg <= 50) {
            System.out.println("Grade : D");
        } 
        else {
            System.out.println("Grade : Fail");
        }

        sc.close();
    }
}