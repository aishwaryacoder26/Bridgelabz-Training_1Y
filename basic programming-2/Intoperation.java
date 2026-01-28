import java.util.Scanner;
class Intoperation{
public static void main(String args[]){
Scanner op=new Scanner(System.in);
System.out.println("Enter the value of a:");
int a=op.nextInt();
System.out.println("Enter the value of b:");
int b=op.nextInt();
System.out.println("Enter the value of c:");
int c=op.nextInt();
int q=a+b*c;
int r=a*b+c;
int s=c+a/b;
int u=a%b+c;
System.out.println("The value of a+b*c:"+q);
System.out.println("The value of a*b+c:"+r);
System.out.println("The value of c+a/b:"+s);
System.out.println("The value of a%b+c:"+u);
}
}