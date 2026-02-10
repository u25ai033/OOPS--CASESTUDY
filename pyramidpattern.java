class Pyramid 
{
    void printPyramid(int rows) 
    {
        for (int i = 0; i < rows; i++) 
        {
            // spaces
            for (int s = rows - i; s > 1; s--) 
            {
                System.out.print("  ");
            }
            // left side (1, 2, 4, ...)
            int num = 1;
            for (int j = 0; j <= i; j++) 
            {
                System.out.print(num + " ");
                num *= 2;
            }
            // right side (..., 4, 2, 1)
            num /= 4;
            for (int j = 0; j < i; j++) 
            {
                System.out.print(num + " ");
                num /= 2;
            }
            System.out.println();
        }
    }
}
public class pyramidpattern
{
    public static void main(String[] args) 
    {
        Pyramid p = new Pyramid();  
        p.printPyramid(8);           
    }
}
