import java.util.Scanner;
public class Geometry 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter width height x y of R1: ");
        A r1 = new A(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        double r1Left   = r1.x - r1.w / 2;
        double r1Right  = r1.x + r1.w / 2;
        double r1Top    = r1.y + r1.h / 2;
        double r1Bottom = r1.y - r1.h / 2;
        System.out.print("Enter width height x y of R2: ");
        B r2 = new B(sc.nextDouble(), sc.nextDouble(),sc.nextDouble(), sc.nextDouble());
        double r2Left   = r2.x - r2.w / 2;
        double r2Right  = r2.x + r2.w / 2;
        double r2Top    = r2.y + r2.h / 2;
        double r2Bottom = r2.y - r2.h / 2;
        if (r2Left >= r1Left && r2Right <= r1Right && r2Top <= r1Top && r2Bottom >= r1Bottom) 
         {
            System.out.println("r2 is inside r1");
         } 
        else if (Math.abs(r1.x - r2.x) < (r1.w + r2.w) / 2 && Math.abs(r1.y - r2.y) < (r1.h + r2.h) / 2)
         {
            System.out.println("r2 overlaps r1");
         }  
         else 
         {
            System.out.println("r2 does not overlap r1");
         }
        sc.close();
    }
}
class A 
{
    double w, h, x, y;
    A(double w, double h, double x, double y) 
    {
        this.w = w;
        this.h = h;
        this.x = x;
        this.y = y;
    }
}
class B 
{
    double w, h, x, y;
    B(double w, double h, double x, double y) 
    {
        this.w = w;
        this.h = h;
        this.x = x;
        this.y = y;
    }
}