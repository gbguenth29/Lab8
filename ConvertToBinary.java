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
            StringBuffer sb = new StringBuffer();
            while (number > 0){
                if (number % 2 == 0){
                    sb.insert(0, 0);
                } else {
                    sb.insert(0, 1);
                }
                number = number/2;
            }

            System.out.println("The equivalent binary number is: " + sb.toString());
            System.out.println("Press Enter to continue");
            if (sc.nextLine().isEmpty()){
                System.out.print("\033[H\033[2J");
                System.out.flush();
                System.out.println("Enter an integer from 0 to 2,147,483,647 (inclusive). type 'done' to stop.");
                input = sc.next();
            } else { 
                sc.close();
            }
        }
    }
}