import java.util.Scanner;

public class GetUserName
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String firstName;
        String lastName;

        String name = SafeInput.getNonZeroLenString(in,"Enter name");
        System.out.println(name);

        firstName = SafeInput.getNonZeroLenString(in,"Enter first name");
        lastName = SafeInput.getNonZeroLenString(in,"Enter last name");

        System.out.println(firstName + " " + lastName);
    }
}