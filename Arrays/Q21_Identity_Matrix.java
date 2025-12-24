import java.util.Scanner;
public class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[][]a=new int[n][n];
for(int i=0;i<n;i++)
for(int j=0;j<n;j++)
a[i][j]=sc.nextInt();
int f=1;
for(int i=0;i<n;i++)
for(int j=0;j<n;j++)
if((i==j && a[i][j]!=1)||(i!=j && a[i][j]!=0))f=0;
if(f==1)
System.out.println("Yes");
else
System.out.println("No");
}
}