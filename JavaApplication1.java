package javaapplication1;
import java.util.Scanner;
public class JavaApplication1 {

    public static void main(String[] args) {
       Scanner reader = new Scanner(System.in);

        System.out.println("Select operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");

        while (true) {
            System.out.print("Enter choice(1/2/3/4): ");
            String choice = reader.next();

            if (choice.matches("[1-4]")) {
                try {
                    System.out.print("Enter first number: ");
                    double num1 = reader.nextDouble();

                    System.out.print("Enter second number: ");
                    double num2 = reader.nextDouble();

                    double result = 0;

                    switch (choice) {
                        case "1":
                            result = num1 + num2;
                            System.out.println(num1 + " + " + num2 + " = " + result);
                            break;
                        case "2":
                            result = num1 - num2;
                            System.out.println(num1 + " - " + num2 + " = " + result);
                            break;
                        case "3":
                            result = num1 * num2;
                            System.out.println(num1 + " * " + num2 + " = " + result);
                            break;
                        case "4":
                            if (num2 != 0) {
                                result = num1 / num2;
                                System.out.println(num1 + " / " + num2 + " = " + result);
                            } else {
                                System.out.println("Division by zero is not allowed.");
                                continue;
                            }
                            break;
                    }

                    System.out.print("Let's do the next calculation? (yes/no): ");
                    String nextCalculation = reader.next();
                    if (nextCalculation.equalsIgnoreCase("no")) {
                        break;
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    reader.next();
                }
            } else {
                System.out.println("Invalid Input");
            }
        }
        reader.close();
    }
}