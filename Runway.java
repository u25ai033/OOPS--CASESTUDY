
import java.util.Scanner;
public class Runway
{
   public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("velocity: ");
     double v = sc.nextDouble();
     System.out.println("accelaration: ");
     double a = sc.nextDouble();
     runwaylength A=new runwaylength(v,a);
     A.displaylength();
     sc.close();
    }
}
class runwaylength
{
     double a,v,l;
     runwaylength(double v,double a)
     {
        this.v=v;
        this.a=a;
     }
    public void calclength()
    {
        l=(v*v)/(2*a);
    }
    public void displaylength()
    {
        calclength();
        System.out.println("runway length:" +l);
    }
}