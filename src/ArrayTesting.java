import java.util.Random;
import java.util.Scanner;

public class ArrayTesting
{
    public static void main(String[] args)
    {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);

        // Part 1
        int [] dataPoints = new int[30];

        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(50) + 1;
        }

        System.out.println("Array values: ");
        for (int i = 0; i < dataPoints.length; i++)
        {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1)
            {
                System.out.print(" | ");
            }
        }
        System.out.println();

        double sum = 0;
        double average = 0;
        for (int element: dataPoints)
        {
            sum = sum + element;
        }

        average = sum / dataPoints.length;

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);

        // Part 2
        int value1 = SafeInput.getRangedInt(in, "Enter a value to search for", 1, 50);
        int count = 0;
        for (int element: dataPoints)
        {
            if (element == value1)
            {
                count++;
            }
        }
        System.out.println("Your value " + value1 + " was found " + count + " time(s) in the array");

        int value2 = SafeInput.getRangedInt(in, "Enter a value you search for", 1, 20);
        boolean found = false;
        int position = -1;

        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == value2)
            {
                found = true;
                position = i;
                break;
            }
        }

        if (found)
        {
            System.out.println("Your value " + value2 + " was found at array index " + position);
        }
        else
        {
            System.out.println("Your value " + value2 + " was not found in the array!");
        }
    }
}