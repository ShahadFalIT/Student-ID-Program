package mycode;
public class StudentIDProgram {

   
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    
    public static void computeProduct(int a, int b) {
        int product = a * b;
        if (isEven(product)) {
            System.out.println("Your last 2 digits product is even");
        } else {
            System.out.println("Your last 2 digits product is odd");
        }
    }

    public static void main(String[] args) {
        int studentID = 240020797; 
        System.out.println("My student ID is " + studentID);

        int lastTwo = studentID % 100; 
        int lastDigit = studentID % 10; 

        computeProduct(lastTwo / 10, lastTwo % 10);
        if (isEven(lastDigit)) {
            System.out.println("Your last digit is even");
        } else {
            System.out.println("Your last digit is odd");
        }
    }
}

