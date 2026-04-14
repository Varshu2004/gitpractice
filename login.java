 import java.util.Scanner;

public class login
{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String correctPassword = sc.nextLine();
        
        int attempts = 0;
        
        while(attempts < 3) {
            
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            
            if(password.equals(correctPassword)) {
                System.out.println("Access Granted");
                break;   
            }
            else {
                attempts++;
                System.out.println("Wrong Password");
            }
        }
        
        if(attempts == 3) {
            System.out.println("Blocked");
        }
        
        sc.close();
    }
}


