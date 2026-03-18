import java.util.*;

public class InfiniteLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Infinite do-while loop
        do {
            System.out.println("Enter a number (or type 'exit' to quit): ");
            String input = sc.nextLine();
            
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting loop...");
                break;  // Exit the infinite loop
            }
            
            try {
                int num = Integer.parseInt(input);
                System.out.println("You entered: " + num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or 'exit'.");
            }
            
        } while (true);  // Infinite condition
        
        sc.close();
        System.out.println("Program ended.");
    }
}
