import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {


        int birthMonth;

        Scanner in = new Scanner(System.in);
        System.out.print("Enter your birth month [1-12]: ");
        birthMonth = in.nextInt();

        if (birthMonth >= 1 && birthMonth <= 12)
        {
            System.out.println("Your entered birth month is: " + birthMonth);
        }
        else
        {
            System.out.println("You must enter a valid number [1-12] not: " + birthMonth);
            System.out.println("Run the program again!");
            System.exit(0);
        }

    }
}
