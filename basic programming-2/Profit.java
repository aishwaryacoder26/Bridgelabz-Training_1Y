import java.util.Scanner;
class Profit{
	public static void main(String args[]){
		Scanner P=new Scanner(System.in);
		System.out.println("Enter the cost price");
		int c=P.nextInt();
		System.out.println("Enter the selling price");
		int s=P.nextInt();
		int pro = s-c;
		double perpro=pro*100/c;
		System.out.println("The Cost  Price:"+c);
		System.out.println("The Selling Price:"+s);
		System.out.println("PROFIT:"+pro);
		System.out.println("PROFIT%:"+perpro);
	}
}