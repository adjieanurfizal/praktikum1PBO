import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter a number of test case: ");
        int T = scn.nextInt();

        for (int i = 0; i < T; i++) {
            try {
                long n = scn.nextLong();
                System.out.println(n + "Can be fitted in: ");
                
                if (n >= Byte.MIN_VALUE && n <= Byte.MAX_VALUE) 
                    System.out.println("* byte");
                if (n >= Short.MIN_VALUE && n <= Short.MAX_VALUE) 
                    System.out.println("* short");
                if (n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE) 
                    System.out.println("* int12");
                if (n >= Long.MIN_VALUE && n <= Long.MAX_VALUE) 
                    System.out.println("* long");
            } catch (Exception e) {
                System.out.println(scn.next() + " can't be fitted anywhere.");
            } 
        }
        scn.close();
    }
}