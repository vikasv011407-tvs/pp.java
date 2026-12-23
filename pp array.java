package pp.java;

import java.util.Scanner;

public class array {
	private static int i;

	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		System.out.println("Enter your first name");
		String name= ob.next();
		System.out.println("Enter your last name");
		String lastname=ob.next();
		System.out.println("");
		System.out.println("__________________________________________________________");
		System.out.print("Name:");
		String name1=ob.next();
		System.out.print("DOB:");
		String dob=ob.next();
		System.out.print("Section:");
		String sec=ob.next();
		System.out.print("Age:");
		int age=ob.nextInt();
		
		String nam=ob.nextLine();
		System.out.println(nam);
		
		System.out.print("Enter a:");
		int a=ob.nextInt();
		System.out.print("Enter b:");
		int b=ob.nextInt();
		
		System.out.println("Addition:"+(a+b));
		System.out.println("Subtraction:"+(a-b));
		System.out.println(a*b);
		System.out.println(a%b);
		System.out.println(a/b);
	System.out.println("__________________________________________________________");

		
//		
		int ar[]= {10,23,56,98,0,767,2};
		int min=ar[0];
		System.out.println("minimum is:");
		for(int i=1;i<ar.length;i++) {
			if(ar[i]<min) {
				min=ar[i];
		
			}
		}
		System.out.println(min);

//		System.out.println("__________________________________________________________");
int arr[]= {4,9,5,4,6,45,645};
System.out.println("odd no is:");
for(int i =0;i<arr.length;i++);{
	if (arr[i]%2!=0);{
		System.out.println(arr[i]);
			}
		}


	}
}

