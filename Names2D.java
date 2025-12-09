/*
 * Activity 3.3.3
*/
public class Names2D
{
  public static void main(String[] args)
  {
    String[][] names = {{"Ari", "Avery", "Ash", "Aman"},
                        {"Brynn", "Bodie", "Bo", "Barrie"},
                        {"Cris", "Carter", "Cali", "Ari"}};
    
    
    System.out.print("Determine if there are duplicate names: ");
    if (hasDuplicates(names)) 
    {
        System.out.println("true");
    } 
    else 
    {
        System.out.println("false");
    }
    
    System.out.println("\nAccess consecutive pairs of elements in each row:");
    for (int i = 0; i < names.length; i++) 
    {
        for (int j = 0; j < names[i].length - 1; j++) 
        {
            System.out.println(names[i][j] + "," + names[i][j+1]);
        }
    }
    
    System.out.println("\nReverse the order of the elements in second column:");
    int colIndex = 1;
    int numRows = names.length;
    
    for (int i = 0; i < numRows / 2; i++) 
    {
        String temp = names[i][colIndex];
        names[i][colIndex] = names[numRows - 1 - i][colIndex];
        names[numRows - 1 - i][colIndex] = temp;
    }
    
    printArray(names);
    
    System.out.println("\nShift an element in a row: Shift the first name in the first row left to the last name in the row:");
    int rowIndex = 0;
    String firstElement = names[rowIndex][0];
    
    for (int j = 0; j < names[rowIndex].length - 1; j++) 
    {
        names[rowIndex][j] = names[rowIndex][j+1];
    }
    
    names[rowIndex][names[rowIndex].length - 1] = firstElement;
    
    printArray(names);
    
    System.out.println("\nShift an element in a column: Shift the third name in the first row down to the last row:");
    colIndex = 3;
    
    // The previous shift already changed the array.
    // names[0][2] is now "Aman". This is the element to shift down.
    String elementToShift = names[0][2]; // Element to shift: "Aman"
    
    // Shift elements in column 2 (index 2) down
    int shiftColIndex = 2;
    String temp = names[names.length - 1][shiftColIndex]; // Save the last element, "Cali"
    
    // Shift the row elements *below* names[0][2] down one slot.
    for (int i = names.length - 1; i > 0; i--) 
    {
        names[i][shiftColIndex] = names[i - 1][shiftColIndex];
    }

    // Place the element from the top at the bottom
    names[names.length - 1][shiftColIndex] = elementToShift;
    
    // Restore the first element
    names[0][shiftColIndex] = temp;
    
    printArray(names);
  }
  
  public static boolean hasDuplicates(String[][] arr) 
  {
      for (int r1 = 0; r1 < arr.length; r1++) 
      {
          for (int c1 = 0; c1 < arr[r1].length; c1++) 
          {
              String current = arr[r1][c1];
              
              for (int r2 = 0; r2 < arr.length; r2++) 
              {
                  for (int c2 = 0; c2 < arr[r2].length; c2++) 
                  {
                      if (r1 == r2 && c1 == c2) 
                      {
                          continue;
                      }
                      
                      if (current.equals(arr[r2][c2])) 
                      {
                          return true;
                      }
                  }
              }
          }
      }
      return false;
  }
  
  public static void printArray(String[][] arr) 
  {
      for (String[] row : arr) 
      {
          for (int j = 0; j < row.length; j++) 
          {
              System.out.print(row[j]);
              if (j < row.length - 1) 
              {
                  System.out.print(" ");
              }
          }
          System.out.println();
      }
  }
}