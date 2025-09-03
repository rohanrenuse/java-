import java.util.Scanner;

public class ConditionalOperator {
    public static void main(String[] args) {

        int score;
        String result;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your score ");
        score = sc.nextInt();

        // Assign "Pass" if score >= 40, otherwise "Fail"
        result = (score >= 40) ? "Pass" : "Fail";

        System.out.println("Result: " + result);
        sc.close();
    }
}
