import java.util.Scanner;
public class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
int r=sc.nextInt();
int c=sc.nextInt();
int[][]a=new int[r][c];
for(int i=0;i<r;i++)
for(int j=0;j<c;j++)
a[i][j]=sc.nextInt();
int min=Integer.MAX_VALUE;
for(int i=0;i<r;i++)
{
int s=0;
for(int j=0;j<c;j++)
s+=a[i][j];
if(s<min)min=s;
}
System.out.println(min);
}
}