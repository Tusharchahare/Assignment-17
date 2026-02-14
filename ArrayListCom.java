import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListCom {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Element in 1st ArrayList ");
		    int a=sc.nextInt();
		
		for(int i=0;i<a;i++) {
			arr.add(sc.nextInt());
		}
		ArrayList<Integer> abc=new ArrayList<Integer>();
		
		System.out.println("Element in 2nd ArrayList");
		    int b=sc.nextInt();
		
		for(int i=0;i<b;i++) {
			abc.add(sc.nextInt());
		}
		
		if(arr.equals(abc)) {
			System.out.println("ArrayList is Equal");
		}else
		    System.out.println("ArrayList is Not Equal");

	}

}