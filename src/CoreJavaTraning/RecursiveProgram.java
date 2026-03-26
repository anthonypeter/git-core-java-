package CoreJavaTraning;

public class RecursiveProgram {
		
		
		   public static int sum(int n) {

		        if (n == 1) {          // Base condition
		            return 1;
		        }

		        return n + sum(n - 1); // Recursive call
		    }

		    public static void main(String[] args) {

		        int result = sum(10);

		        System.out.println("Sum from 1 to 10 is: " + result);
		    }
		}

			
