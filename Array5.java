package Arrays;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class Array5
{
    
    public static void main(String[]args)
    {
        int myArray[][] =
        {
            {4, -7, 0},
            {6, 3, -9},
        };
        
        for (int row = 0; row < myArray.length; row++)
        {
            for (int col = 0; col < myArray[0].length; col++)
            {
                System.out.println(myArray[row][col]);
            }
            System.out.println();
        }
    }
}

