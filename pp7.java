package pp.java;

import java.util.Scanner;

public class pp7 {
	public static void main(String[] args) {
	
//		Bitwise
		
//		AND
		System.out.println(10&13);
		System.out.println(34&45);
		System.out.println(78&87);
		System.out.println(16&35);
		System.out.println("____________________________________________");
		
//		OR
		System.out.println(17|19);
		System.out.println(16|35);
		System.out.println(45|67);
		System.out.println(64|86);
		System.out.println("____________________________________________");
		
//		XOR
		System.out.println(47^89);
		System.out.println(4^5);
		System.out.println(67^87);
		System.out.println(98^24);
		System.out.println("____________________________________________");
		
//		XOR swap
		
		int a=20;
		int b=30;
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("enter a:"+" "+a);
		System.out.println("enter b:"+" "+b);
		System.out.println("____________________________________________");
		
//		Left shift
		
		System.out.println(a<<1);
		System.out.println(b<<1);
		System.out.println(a<<2);
		System.out.println(b<<2);
		System.out.println(a<<10);
		System.out.println(b<<10);
		System.out.println("____________________________________________");
		
//		Right shift
		
		System.out.println(a>>1);
		System.out.println(b>>1);
		System.out.println(a>>2);
		System.out.println(b>>2);
		System.out.println(a>>10);
		System.out.println(b>>10);
		System.out.println("____________________________________________");
		
//		Post-Pre increament and decreament
		
		a=a++ + ++b;
		System.out.println(a);
		a=++a + ++b;
		System.out.println(a);
		a=a-- + --b;
		System.out.println(a);
		a=--a + --b;
		System.out.println(a);
		System.out.println("____________________________________________");
		
		int x=7;
		int y=8;
		int z=6;
		x=--y + y++ +x++;
		z=x++ - --z+y;
		y=z++ + --z;
		System.out.println(x);
		System.out.println(y);
		System.out.println(z);
		System.out.println("____________________________________________");
		
		 x=2;
		 y=3;
		 x=y-- + y++ * ++x;
		 y= x++ * --y;
		 System.out.println(x);
		 System.out.println(y);
		
		 System.out.println("___________________________________________");
		 
//		 2d Array
		 
		 String[][] str= {
				 {"java","c","HTML","css"},
				 {"vt","vT","rR","Mm"}
				 
				 };
		 System.out.println(str[1][3]);	 
		 
		 char[][] chr= {
				 {'r','t','v'},
				 
				 
		 };
		 System.out.println(chr[0][1]);	 
		 System.out.println("___________________________________________");
		 
		 Scanner sc=new Scanner(System.in);
		 int row=sc.nextInt();
		 int col=sc.nextInt();
		 int[][] nums=new int[row][col];
		 
		 for(int i=0;i<row;i++) {
			 for(int j=0;j<col;j++) {
			 nums[i][j]=sc.nextInt();
		 
			 }
		 }
		 for(int i=0;i<row;i++) {
			 for(int j=0;j<col;j++) {
				 System.out.print(nums[i][j]+" ");
			 }
			 System.out.println();
		 }
		 		 
	}
}

