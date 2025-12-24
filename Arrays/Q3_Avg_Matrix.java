import java.util.Scanner;
public class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
int r=sc.nextInt();
int c=sc.nextInt();
double s=0;
for(int i=0;i<r;i++)
for(int j=0;j<c;j++)
s+=sc.nextInt();
System.out.printf("%.2f",s/(r*c));
}
}