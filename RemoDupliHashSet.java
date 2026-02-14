
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class RemoDupliHashSet {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);

		ArrayList<Integer> list=new ArrayList<Integer>();
		
		System.out.println("Enter a N");
		    int n=sc.nextInt();


		
		System.out.println("Enter a Elements");
		    for(int i=0;i<n;i++) {
			    list.add(sc.nextInt());

		}
		HashSet<Integer> hs=new HashSet<Integer>();
		
		    for(int i=0;i<n;i++) {

			    hs.add(list.get(i));
		}
		System.out.println("Unique Element is :");
		    for (Integer x : hs) {
			    System.out.println(x);

                
			
		}
		
		

	}

}