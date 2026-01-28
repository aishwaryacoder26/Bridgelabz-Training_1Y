import java.util.Scanner;
class Persq{
public static void main(String[]args){
Scanner side=new Scanner(System.in);
System.out.println("Enter the side of a square:-");
int s=side.nextInt();
int peri=4*s;
System.out.println("The Length of the side is:-"+s);
System.out.println("whose perimeter of Square is:-"+peri);
} 
}