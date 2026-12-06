import java.util.Scanner;

/**
 * Write a description of class PostFixCalculator here.
 *
 * @author Grace Guenthner
 * @version 12.06.26
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a postfix expression or 'done' to end.");
        String input = sc.nextLine();
        while (!input.equals("done")){
            Stack<Double> myStack = new Stack<Double>();
            String[] inp = input.split(" ");

            for (int i = 0; i < inp.length; i++){
                String value = inp[i];

                //check for operators
                if (value.equals("-") || value.equals("+") || value.equals("*") || value.equals("/")){
                    double second = myStack.pop();
                    double first = myStack.pop();
                    double answer = 0;

                    //perform operation
                    if (value.equals("-")){
                        answer = first - second;
                    } else if (value.equals("+")){
                        answer = first + second;
                    } else if (value.equals("*")){
                        answer = first * second;
                    } else if (value.equals("/")){
                        answer = first/second;
                    }
                    myStack.push(answer);
                } else {
                    //otherwise add the number to the stack
                    myStack.push(Double.valueOf(value));
                }
            }
            double result = myStack.pop();
            
            System.out.println("The expression " + input + " evalues to " + result);
            System.out.println("Press Enter to continue");
            input = sc.nextLine();
            if (input.isEmpty()){
                System.out.print("\u000C");
                System.out.println("Please enter a postfix expression or 'done' to end.");
                input = sc.nextLine();
            }

        }
    }
}