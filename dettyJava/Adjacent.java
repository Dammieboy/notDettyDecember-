import java.util.Scanner;

public class Adjacent {
    public static void main(String[] args) {
        Scanner inputNumber = new Scanner(System.in);

        System.out.print("Enter Number (Enter 22 to stop): ");
        int enteredNumber = inputNumber.nextInt();
        
        //for(;;)System.out.println("*");

        while (enteredNumber != 22) {
            if (enteredNumber >= 1 && enteredNumber <= 15) {
                for (int astercount = 1; astercount <= enteredNumber; astercount++) {
                    System.out.print("*");
                }
                System.out.println();
            } else {
                System.out.println("Please enter a number between 1 and 15.");
            }

      
            System.out.print("Enter Number (Enter 22 to stop): ");
            enteredNumber = inputNumber.nextInt();
        }
        
       
    }
}








