import java.util.Scanner;
public class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
int r=sc.nextInt();
int c=sc.nextInt();
int m=sc.nextInt();
for(int i=0;i<r;i++)
for(int j=(i==0?1:0);j<c;j++)
{
int x=sc.nextInt();
if(x>m)m=x;
}
System.out.println(m);
}
}