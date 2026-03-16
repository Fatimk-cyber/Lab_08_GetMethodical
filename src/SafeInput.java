import java.util.Scanner;

public class SafeInput
{

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        }
        while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid input. Enter an integer.");
                pipe.nextLine();
            }

        }while(!done);

        return value;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid input. Enter a number.");
                pipe.nextLine();
            }

        }while(!done);

        return value;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();

                if(value >= low && value <= high)
                    done = true;
                else
                    System.out.println("Input out of range.");
            }
            else
            {
                System.out.println("Invalid input. Enter an integer.");
                pipe.nextLine();
            }

        }while(!done);

        return value;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();

                if(value >= low && value <= high)
                    done = true;
                else
                    System.out.println("Input out of range.");
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }

        }while(!done);

        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if(response.equalsIgnoreCase("Y"))
                return true;

            if(response.equalsIgnoreCase("N"))
                return false;

            System.out.println("Invalid input. Enter Y or N.");

        }while(true);
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String value;

        do
        {
            System.out.print("\n" + prompt + ": ");
            value = pipe.nextLine();

            if(value.matches(regEx))
                return value;

            System.out.println("Invalid format.");

        }while(true);
    }

    public static void prettyHeader(String msg)
    {
        int width = 60;
        int msgLength = msg.length();
        int spaces = (width - 6 - msgLength) / 2;

        for(int i = 0; i < width; i++)
            System.out.print("*");

        System.out.println();

        System.out.print("***");

        for(int i = 0; i < spaces; i++)
            System.out.print(" ");

        System.out.print(msg);

        for(int i = 0; i < (width - 6 - msgLength - spaces); i++)
            System.out.print(" ");

        System.out.println("***");

        for(int i = 0; i < width; i++)
            System.out.print("*");

        System.out.println();
    }
}

