import java.util.Scanner;

/**
 * Write a description of class ConvertToBinary here.
 *
 * @author Grace Guenthner
 * @version 12.06.26
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer from 0 to 2,147,483,647 (inclusive). type 'done' to stop.");
        String input = sc.next();
        while (!input.equals("done")){
            Integer number = Integer.valueOf(input);
            Stack<Integer> stack = new Stack<Integer>();
            if (number == 0){
                stack.push(0);
            }
            while (number > 0){
                if (number % 2 == 0){
                    stack.push(0);
                } else {
                    stack.push(1);
                }
                number = number/2;
            }

            System.out.println("The equivalent binary number is: ");
            while (!stack.isEmpty()){
                System.out.print(stack.pop());
            }
            System.out.println();
            System.out.println("Press Enter to continue");
            sc.nextLine();
            input = sc.nextLine();
            if (input.isEmpty()){
                System.out.print("\u000C");
                System.out.println("Enter an integer from 0 to 2,147,483,647 (inclusive). type 'done' to stop.");
                input = sc.next();
            }
        }
    }
}