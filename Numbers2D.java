/*
 * Activity 3.3.3
*/
public class Numbers2D
{
  public static void main(String[] args)
  {
    int[][] numbers = { {1,5,3,8,-3,0,3},
                        {4,4,8,0,3,-1,1}, 
                        {0,3,8,4,-2,7, 6} };

    int sum = 0;
    int min = numbers[0][0];
    int max = numbers[0][0]; 
    int negativeCount = 0;
    int totalElements = 0;

    for (int[] row : numbers)
    {
      for (int element : row)
      {
        sum += element;

        if (element < min)
        {
          min = element;
        }

        if (element > max)
        {
          max = element;
        }

        if (element < 0)
        {
          negativeCount++;
        }
        
        totalElements++;
      }
    }

    double average = (double) sum / totalElements;

    System.out.println("--- Analysis of 2D Array ---");
    System.out.println("Sum of all elements: " + sum);
    System.out.println("Total number of elements: " + totalElements);
    System.out.println("Average of all elements: " + average);
    System.out.println("Minimum value: " + min);
    System.out.println("Maximum value: " + max);
    System.out.println("Count of negative values: " + negativeCount);
  }
}