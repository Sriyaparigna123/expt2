package exp2;
import java.util.Scanner;

public class expt2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Product price: ");
		double price=sc.nextDouble();
		System.out.print("Enter Quantity: ");
		int qty=sc.nextInt();
		double total=price*qty;
		double discount=total*0.10;
		double finalAmount=total-discount;
		System.out.println("Total Amount:"  +total);
		System.out.println("Discount:" +discount);
		System.out.println("Final Amount:" +finalAmount);
		
	}

}
