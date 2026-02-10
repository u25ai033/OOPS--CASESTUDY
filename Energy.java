import java.util.Scanner;
public class Energy 
{
   public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("Final temperature: ");
     double f = sc.nextDouble();
     System.out.println("initial temperature: ");
     double i = sc.nextDouble();
     System.out.println("weight of water: ");
     double w = sc.nextDouble();
     energyneeded A=new energyneeded(f,i,w);
     A.displayenergy();
     sc.close();
    }
}
class energyneeded
{
     double a,f,i,w;
     energyneeded(double f,double i,double w)
     {
        this.f=f;
        this.i=i;
        this.w=w;
     }
    public void calcenergy()
    {
        a=(f-i)*w*4184;
    }
    public void displayenergy()
    {
        calcenergy();
        System.out.println("average accelaration:" +a);
    }
}

