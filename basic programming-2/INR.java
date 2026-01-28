import java.util.Scanner;
class INR{
public static void main(String[]args){
Scanner mrp=new Scanner(System.in);
System.out.println("Enter the unitprice of an item:");
int up=mrp.nextInt();
System.out.println("Enter the quantity of item:");
int qt=mrp.nextInt();
int pp=up*qt;
System.out.println("The total purchase price of items is:INR$"+pp);
System.out.println("if the quantity"+qt);
System.out.println("and Unit Price is"+up);
}
} 