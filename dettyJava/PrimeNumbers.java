import java.util.Scanner; 

public class PrimeNumbers {
    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in); 
        
        System.out.print("Enter a number: ");
        int max = input.nextInt(); 

        System.out.println("Prime numbers from 1 to " + max + ":");

        for (int num = 1; num <= max; num++) {

            int count = 0;

            for (int divisor = 1; divisor <= num; divisor++) {
                if (num % divisor == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(num);
            }
        }

       
    }
}

