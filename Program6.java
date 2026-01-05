public class Program6 {
    public static void main(String[] args) {
        
        int n = 46;
        System.out.println(n+" is:"+check(n));
    }
    public static String check(int n){
        if(n%2==0){
            System.out.println("If block");
            return "Even";
        }
        System.out.println("outside stmt");
        return "odd";
    }
}
