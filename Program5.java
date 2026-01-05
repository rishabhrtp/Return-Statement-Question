public class Program5 {
    public static void main(String[] args) {

        int n = 48;
        System.out.println(n + " is :"+check(n));
    }
    public static String check(int n){
        if(n%2==0){
            return "Even";
        }
        else{
            return "odd";
        }
    }
}
