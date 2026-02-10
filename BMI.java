import java.util.Scanner;
public class BMI 
{
   public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("weight in pounds: ");
     double w = sc.nextDouble();
     System.out.println("height in inches: ");
     double h = sc.nextDouble();
     bodymassindex A=new bodymassindex(w,h);
     A.displayBMI();
     sc.close();
    }
}
class bodymassindex
{
     double w,h,b;
     bodymassindex(double w,double h)
     {
        this.w=w;
        this.h=h;
     }
    public void calcBMI()
    {
        b=(w*0.45359237)/(h*h*0.0254*0.0254);
    }
    public void displayBMI()
    {
        calcBMI();
        System.out.println("BODY MASS INDEX:" +b);
    }
}