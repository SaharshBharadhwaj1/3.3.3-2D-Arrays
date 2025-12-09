public class ImageModifierFRQ
{
  private final int BLACK = 0;
  private final int WHITE = 255;

  int[][] pixelValues = {
      {255, 184, 178, 84, 129},
      {84, 255, 255, 130, 84},
      {78, 255, 0, 0, 78},
      {84, 130, 255, 130, 84}
  };

  public int countWhitePixels()
  {
    int count = 0;
    for (int r = 0; r < pixelValues.length; r++)
    {
      for (int c = 0; c < pixelValues[0].length; c++)
      {
        if (pixelValues[r][c] == WHITE)
        {
          count++;
        }
      }
    }
    return count;
  }

  public void processImage()
  {
    for (int r = 0; r < pixelValues.length - 2; r++)
    {
      for (int c = 0; c < pixelValues[0].length - 2; c++)
      {
        pixelValues[r][c] -= pixelValues[r + 2][c + 2];
        if (pixelValues[r][c] < BLACK)
        {
          pixelValues[r][c] = BLACK;
        }
      }
    }
  }

  public void printArray()
  {
    for (int[] row : pixelValues)
    {
      for (int val : row)
      {
        System.out.print(val + " ");
      }
      System.out.println();
    }
    System.out.println();
  }

  public static void main(String[] args)
  {
    ImageModifierFRQ modifier = new ImageModifierFRQ();
    
    System.out.println("Test Case 1:");
    System.out.println("White Pixels: " + modifier.countWhitePixels());
    modifier.processImage();
    modifier.printArray();

    int[][] testCase2 = {
      {150, 50, 150, 50},
      {150, 50, 150, 50},
      {100, 100, 100, 100},
      {100, 100, 100, 100}
    };
    
    modifier.pixelValues = testCase2;

    System.out.println("Test Case 2:");
    System.out.println("White Pixels: " + modifier.countWhitePixels());
    modifier.processImage();
    modifier.printArray();
  }
}