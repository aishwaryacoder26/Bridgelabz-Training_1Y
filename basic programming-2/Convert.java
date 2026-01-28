import java.util.Scanner;
class Convert{
public static void main(String args[]){
Scanner Convert = new Scanner(System.in);
System.out.println("Enter Kilometer");
double k=Convert.nextInt();
double M=k*1.60;
System.out.println("The value of Miles after conversion:"+M);
}
}