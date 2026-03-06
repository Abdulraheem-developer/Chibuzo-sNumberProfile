import java.util.Scanner;

public class NumberProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        checkAllFunctions(number);
    }

    public static void checkAllFunctions(int number) {

        isOddOrEven(number);
        getFactorial(number);
        checkIfSquare(number);
        checkIfNatural(number);
        isWholeNumber(number);
        checkPalindrome(number);

        if(isComposite(number)){
            System.out.println(number + " is composite");
        } else{
            System.out.println(number + " is not composite");
        }
    }

    public static void isOddOrEven(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is even");
        } else {
            System.out.println(number + " is odd");
        }
    }

    public static void getFactorial(int number) {
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println("Factorial: " + factorial);
    }

    public static void checkIfSquare(int number) {
        int sqrt = (int) Math.sqrt(number);

        if (sqrt * sqrt == number) {
            System.out.println(number + " is a square number");
        }
    }

    public static void checkIfNatural(int number) {
        if(number > 0){
            System.out.println(number + " is a natural number");
        }
    }

    public static void isWholeNumber(int number) {
        if(number >= 0){
            System.out.println(number + " is a whole number");
        }
    }

    public static boolean isComposite(int number) {
        int count = 0;
        for (int index = 1; index <= number; index++) {
            if (number % index == 0) {
                count++;
            }
        }
        return count > 2;
    }

    public static void checkPalindrome(int number) {

        int original = number;
        int reverse = 0;
        while (number > 0) {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number /= 10;
        }
        if (original == reverse) {
            System.out.println(number + " is a palindrome");
        } else {
            System.out.println(number + " is not a palindrome");
        }
    }

}