import java.util.Scanner;

public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String name = SafeInput.getNonZeroLenString(in,"Enter name");
        System.out.println(name);

        int num = SafeInput.getInt(in, "Enter an integer");
        System.out.println("You entered: " + num);

        int number = SafeInput.getRangedInt(in, "Enter a number", 1, 10);
        System.out.println("You entered: " + number);

        double d = SafeInput.getRangedDouble(in, "Enter a double", 1.0, 10.0);
        System.out.println("You entered: " + d);

        String ssn;
        ssn = SafeInput.getRegExString(in, "Enter SSN", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN entered: " + ssn);

        boolean confirm = SafeInput.getYNConfirm(in, "Continue?");
        System.out.println("Answer: " + confirm);

    }
}
