import java.util.ArrayList;
import java.util.Scanner;

public class ArrlistToArr {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> abc=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		    int n=sc.nextInt();
		
		System.out.println("Enter ArrayList Elements :");
		    for(int i=0;i<n;i++) {
			    abc.add(sc.nextInt());
		}
	


		Integer xyz[]=abc.toArray(new Integer[0]);
		
		System.out.println("Array Elements are :");
		    for (Integer i : xyz) {
			    System.out.println(i);
			
		}
	}

}