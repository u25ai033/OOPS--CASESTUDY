import java.util.Scanner;
public class Acceleration 
{
    public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("ending velocity: ");
     double Vo = sc.nextDouble();
     System.out.println("starting velocity: ");
     double Vt = sc.nextDouble();
     System.out.println("time spent: ");
     double t = sc.nextDouble();
     averageaccelaration A=new averageaccelaration(Vo,Vt,t);
     A.displayaccelaration();
     sc.close();
    }
}
class averageaccelaration
{
     double a,Vo,Vt,t;
     averageaccelaration(double Vo,double Vt,double t)
     {
        this.Vo=Vo;
        this.Vt=Vt;
        this.t=t;
     }
    public void calcaccelaration()
    {
        a=(Vo-Vt)/t;
    }
    public void displayaccelaration()
    {
        calcaccelaration();
        System.out.println("average accelaration:" +a);
    }
}
