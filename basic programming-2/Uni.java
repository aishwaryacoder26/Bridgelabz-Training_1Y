import java.util.Scanner;
class Uni{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Amount of fee:-");
int fee=sc.nextInt();
System.out.println("Enter the Discount in %:-");
double dis=sc.nextInt();
dis = fee * dis / 100.0;
double finalFee = fee - dis;
System.out.println("The Discounted amount is:-"+dis);
System.out.println("The final discounted fee is:-"+finalFee);
}
} 