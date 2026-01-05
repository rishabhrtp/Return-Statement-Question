public class Program2 {
    public static void main(String[] args) {

    
        int x1=10, x2=20;
        int a1=12, a2=42;
        int n1=42, n2=50;

        System.out.println("Total sum is :"+(getSum(x1,x2) + getSum(a1,a2) + getSum(n1,n2)));
    }

    public static double getSum(double x, double y){
        double sum=x+y;
    
        System.out.println("The sum of "+x+" and "+y+"is:"+sum);
        return sum;
    }
}
