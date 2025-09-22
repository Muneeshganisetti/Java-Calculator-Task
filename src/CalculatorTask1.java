
import java.util.Scanner;

int add(int[] numbers) {
    int sum = 0;
    for (int num : numbers) {
        sum += num;
    }
    return sum;
}

int subtract(int[] numbers) {
    int result = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
        result -= numbers[i];
    }
    return result;
}

int multiply(int[] numbers) {
    int result = 1;
    for (int num : numbers) {
        result *= num;
    }
    return result;
}

double division(int[] numbers) {
    double result = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
        if (numbers[i] == 0) {
            IO.println("ERROR.Not Divisible by Zero");
        }
        result /= numbers[i];
    }

    return result;
}
 void main() {
     Scanner sc = new Scanner(System.in);
     boolean running = true;
     while (running) {
         IO.println("Java Calculator");
         IO.println("+");
         IO.println("-");
         IO.println("*");
         IO.println("/");
         IO.println("Type 'exit' to quit");
         IO.println("Select an operation: ");
         String option = sc.next();
         IO.println("Enter the number");
         if (option.equalsIgnoreCase("exit")) {
             running = false;
             IO.println("Exiting Calculator. Goodbye!");
         }
         IO.println("How many numbers do you want to " + option + " ?");
         while (!sc.hasNextInt()) {
             IO.println("Invalid entry. Please enter a number.");
             sc.next();
         }
         int count = sc.nextInt();
         int[] numbers = new int[count];
         for (int i = 0; i < count; i++) {
             System.out.println("Enter number " + (i + 1) + " : ");
             while (!sc.hasNextInt()) {
                 IO.println("Invalid entry. Please enter a number.");
                 sc.next();
             }
             numbers[i] = sc.nextInt();
         }

         int result;

         switch (option) {
             case "+":
                 result = add(numbers);
                 IO.println("Result: " + result);
                 break;
             case "-":
                 result = subtract(numbers);
                 IO.println("Result: " + result);
                 break;
             case "*":
                 result = multiply(numbers);
                 IO.println("Result: " + result);
                 break;
             case "/":
                     double result1 = division(numbers);
                 IO.println("Result: " + result1);
                 break;
             default:
                 IO.println("Invalid operation. Please select +, -, *, or /.");
         }

     }
     sc.close();
 }