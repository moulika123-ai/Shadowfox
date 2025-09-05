import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {   
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=====********* Console Calculator ******** =====");
            System.out.println("1. Basic Arithmetic operation");
            System.out.println("2. Scientific Functions");
            System.out.println("3. Unit Conversions");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ?");

            try {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1: basicArithmetic(); 
                            break;
                    case 2: scientificFunctions(); 
                            break;
                    case 3: unitConversions(); 
                            break;
                    case 4: System.out.println("Exiting Calculator... Goodbye!"); 
                            return;
                    default: System.out.println("❌ Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Please enter a valid number!");
                sc.nextLine(); 
            }
        }
    }


    private static void basicArithmetic() {
        try {
            System.out.print("Enter the first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter the operator (+, -, *, /, %): ");
            char op = sc.next().charAt(0);
            System.out.print("Enter the second number: ");
            double b = sc.nextDouble();

            double result;
            switch (op) {
                case '+': result = a + b; 
                         break;
                case '-': result = a - b; 
                          break;
                case '*': result = a * b; 
                          break;
                case '/': 
                    if (b == 0) throw new ArithmeticException("Division by zero!");
                    result = a / b; 
                    break;
                case '%': result = a % b;
                    break;
                default: throw new IllegalArgumentException("Invalid operator!");
            }
            System.out.println("✅ Result = " + result);
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }


    private static void scientificFunctions() {
        try {
            System.out.println("\nScientific Options:");
            System.out.println("1. Square Root");
            System.out.println("2. Power");
            System.out.println("3. Logarithm");
            System.out.println("4. Trigonometry (sin, cos, tan)");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            double result;
            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    double n = sc.nextDouble();
                    result = Math.sqrt(n);
                    System.out.println("√" + n + " = " + result);
                    break;

                case 2:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    double exp = sc.nextDouble();
                    result = Math.pow(base, exp);
                    System.out.println(base + "^" + exp + " = " + result);
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    double num = sc.nextDouble();
                    if (num <= 0) throw new ArithmeticException("Log undefined for ≤ 0");
                    result = Math.log(num);
                    System.out.println("log(" + num + ") = " + result);
                    break;

                case 4:
                    System.out.print("Enter angle (in degrees): ");
                    double angle = Math.toRadians(sc.nextDouble());
                    System.out.println("sin = " + Math.sin(angle));
                    System.out.println("cos = " + Math.cos(angle));
                    System.out.println("tan = " + Math.tan(angle));
                    break;

                default:
                    System.out.println("❌ Invalid scientific option.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // ---------------- UNIT CONVERSIONS ----------------
    private static void unitConversions() {
        try {
            System.out.println("\nUnit Conversion:");
            System.out.println("1. Temperature (Celsius ↔️ Fahrenheit)");
            System.out.println("2. Currency (USD ↔️ INR)");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter 1 for C→F or 2 for F→C: ");
                    int tempChoice = sc.nextInt();
                    System.out.print("Enter value: ");
                    double temp = sc.nextDouble();
                    if (tempChoice == 1) {
                        System.out.println(temp + "°C = " + (temp * 9/5 + 32) + "°F");
                    } else if (tempChoice == 2) {
                        System.out.println(temp + "°F = " + ((temp - 32) * 5/9) + "°C");
                    } else {
                        System.out.println("❌ Invalid option.");
                    }
                    break;

                case 2:
                    System.out.print("Enter 1 for USD→INR or 2 for INR→USD: ");
                    int curChoice = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    double rate = 83.0; // Example rate
                    if (curChoice == 1) {
                        System.out.println(amt + " USD = " + (amt * rate) + " INR");
                    } else if (curChoice == 2) {
                        System.out.println(amt + " INR = " + (amt / rate) + " USD");
                    } else {
                        System.out.println("❌ Invalid option.");
                    }
                    break;

                default:
                    System.out.println("❌ Invalid conversion option.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
