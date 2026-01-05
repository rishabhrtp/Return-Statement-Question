public class Program4 {
        public static void main(String[] args) {
            System.out.println("From main "+test());
            System.out.println("From main "+demo());
        }

        public static int test (){
            System.out.println("This is test method");
            return 12+3*2;
        }

        public static int demo(){

            System.out.println("This is demo method");
        
            return 12+3*2;
        }
    }

