 import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("x");
        System.out.println("x");
        System.out.println("x");

        Scanner s1 = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        String userName = s1.nextLine();
        System.out.println("hello: " +userName);

        System.out.println("enter your favorite number");
        int favNum = s1.nextInt();
        System.out.println("your favorite number is: " + favNum);

        System.out.println("enter your gpa");
        double favDouble = s1.nextDouble();
        System.out.println("your gpa is: " + favDouble);
        //whitespace needs to be dealt with

        s1.nextLine();

        System.out.println("enter your last name");
        String lastName = s1.nextLine();
        System.out.println("your last name is: " + lastName);





    }
}
