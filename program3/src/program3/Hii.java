package program3;

import java.util.Scanner;

public class Hii {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Eid");
		int eid = sc.nextInt();
		System.out.println("Enter Ename");
		String ename = sc.next();
		System.out.println("Enter Esal");
		double esal = sc.nextDouble();
		System.out.println("Eid:::" + eid);
		System.out.println("Ename:::" + ename);
		System.out.println("Esal:::" + esal);
	}

}
