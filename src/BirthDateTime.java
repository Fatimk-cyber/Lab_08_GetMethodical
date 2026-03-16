import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in,"Enter birth year",1950,2015);
        int month = SafeInput.getRangedInt(in,"Enter birth month",1,12);

        int days;

        switch(month)
        {
            case 2:
                days = 29;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;

            default:
                days = 31;
        }

        int day = SafeInput.getRangedInt(in,"Enter birth day",1,days);
        int hour = SafeInput.getRangedInt(in,"Enter birth hour",1,24);
        int minute = SafeInput.getRangedInt(in,"Enter birth minute",1,59);

        System.out.println("Birth Date: " + month + "/" + day + "/" + year);
        System.out.println("Time: " + hour + ":" + minute);
    }
}