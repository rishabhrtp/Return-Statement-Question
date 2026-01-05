public class Program1 {

    public static void main(String[] args) {

// Declare integer variables
    int x1 = 10, x2 = 20;
    int a1 = 12, a2 = 42;
    int n1 = 42, n2 = 50;
// Call getSum() method
    double sum1 = getSum(x1, x2);
    double sum2 = getSum(a1, a2);
    double sum3 = getSum(n1, n2);
// Calculate total sum
    double totalSum = sum1 + sum2 + sum3;
// Print total sum
    System.out.println("Total sum is : " + totalSum);
    }

// Method to calculate sum of two numbers
    public static double getSum(double x, double y) {

    double sum = x + y;
    System.out.println("The sum of " + x + " and " + y + " is : " + sum);
    return sum; // return statement must be inside method
    }
}
