import java.util.Scanner;

public class SafeInput
{
    /**
     * Part A:
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    /**
     * Part B:
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int value = 0;
        boolean gotAValue = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                gotAValue = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Your value of: " + trash + " was invalid - please enter an integer!");
            }
        } while (!gotAValue);
        return value;
    }

    /**
     * Part C:
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double value = 0;
        boolean gotAValue = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                gotAValue = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Your value of: " + trash + " was invalid - please enter a double value!");
            }
        } while (!gotAValue);
        return value;
    }

    /**
     * Part D
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value = 0;
        boolean gotAValue = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();

                if (value >= low && value <= high)
                {
                    gotAValue = true;
                }
                else
                {
                    System.out.println("Your input is out of range - please enter within: " + low + " - " + high + "!");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Your value of: " + trash + " was invalid - please enter an integer value!");
            }
        } while (!gotAValue);
        return value;
    }

    /**
     * Part E
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value = 0;
        boolean gotAValue = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();

                if (value >= low && value <= high) {
                    gotAValue = true;
                } else {
                    System.out.println("Your input is out of range - please enter within: " + low + " - " + high + "!");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Your value of: " + trash + " was invalid - please enter a double value!");
            }
        } while (!gotAValue);
        return value;
    }

    /**
     * Part F
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean gotAValue = false;
        boolean result = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("Yes"))
            {
                gotAValue = true;
                result = true;
            }
            else if (response.equalsIgnoreCase("N") || response.equalsIgnoreCase("No"))
            {
                result = false;
                gotAValue = true;
            }
            else
            {
                System.out.println("Your input is invalid - please enter Y or N!");
            }
        } while (!gotAValue);
        return result;
    }

    /**
     * Part G
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response = "";
        boolean gotAValue = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();

            if (response.matches(regEx))
            {
                gotAValue = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Your input doesn't match the pattern!");
            }
        } while (!gotAValue);
        return response;
    }
}
