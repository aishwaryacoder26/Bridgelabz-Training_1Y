import java.util.Scanner;
class Dist{
public static void main(String args[]){
Scanner d =new Scanner(System.in);
System.out.println("Enter the distance in feet:");
int distanceInFeet=d.nextInt();
double y=distanceInFeet/3;
double m=distanceInFeet/5;
System.out.println("The distance in Yard is:"+y);
System.out.println("The distance in Miles is:"+m);
}
}