import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String again="yes";
        for (int i = 1; again.equalsIgnoreCase("yes"); i++) {

            System.out.println("Enter First number");
            double firstNumber = scanner.nextDouble();

            System.out.println("Enter Second number");
            double secondNumber = scanner.nextDouble();

            System.out.println("Select Operation");
            System.out.println("1: Addition ");
            System.out.println("2: Subtraction ");
            System.out.println("3: Multiplication ");
            System.out.println("4: Division ");
            System.out.println("5: Modulus ");


            int choice = scanner.nextInt();
            double result;
            switch (choice) {
                case 1:
                    result = firstNumber + secondNumber;
                    System.out.println("Addition is :" + result);
                    break;
                case 2:
                    result = firstNumber - secondNumber;
                    System.out.println("Subtraction is :" + result);
                    break;
                case 3:
                    result = firstNumber * secondNumber;
                    System.out.println("Multiplication is :" + result);
                    break;
                case 4:
                    result = firstNumber / secondNumber;
                    System.out.println("Divison is :" + result);
                    break;
                case 5:
                    result = firstNumber % secondNumber;
                    System.out.println("Modulo Divison is :" + result);
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;


            }
            System.out.println("Do You want to perform another Calculation? (Yes/No):");
             again = scanner.next();
        }
        System.out.println("Thank You For using Calculator");
    }
}