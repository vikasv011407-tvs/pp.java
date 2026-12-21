package pp.java;



public class pt4 {
	public static void main(String[] args) {

//		Sum
		int arr[]= {5,8,2,4,1,7};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("sum:"+sum);
		
		System.out.println("__________________________________________________");
		
//		Product of the Array
		int mul=1;
		for(int i=0;i<arr.length;i++) {
			mul=mul*arr[i];
		}
		
		System.out.println("Product:"+mul);
		
		System.out.println("____________________________________________________");
		
//		smallest
		
		int min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];	
			}
		}
		System.out.println("min:"+min);
		
		System.out.println("_____________________________________________________");
		
//		even number
		
		System.out.println("even number is:");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);

			}
		}
		
//		odd number
		System.out.println("______________________________________________________");
		System.out.println("odd number is:");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==1) {
				System.out.println(arr[i]);	
				
			}
		}
		System.out.println("Second Method:");
		System.out.println("odd number is");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				System.out.println(arr[i]);
			}
		}
		
		
	    System.out.println("");
	    System.out.println("_______________________________________________________");
		 System.out.println("odd number is");
			for(int i=0;i<arr.length;i++) {
				if(i%2!=0) {
					System.out.println(arr[i]);
				}
			}
			System.out.println("_____________________________________________________");
			System.out.println("even number is:");
			for(int i=1;i<arr.length;i++) {
				if(i%2==0) {
					System.out.println(arr[i]);
				}
				}
			System.out.println("_______________________________________________________");
			
			 int temp=arr[0];
			 for(int i=0;i<arr.length-1;i++) {
				 arr[i]=arr[i+1]; 
			 }
			 arr[arr.length-1]=temp;
			 for(int i=0;i<arr.length;i++) {
				 System.out.print(arr[i]+" ");
		 }
			 System.out.println("");
			System.out.println("______________________________________________");
			 int index=arr.length-1;
			 while (index>=0){
				 System.out.print(arr[index]+" ");
				 index--;
				 
			}
			 System.out.println(" ");
			 int nums[]= {3,5,8,45,12};
			 int n=nums.length;
			 int res[]=new int [n];
			 int j=0;
			 for(int i=n-1;i>=0;i--) {
				 res[j]=nums[i];
				 j++;	 
			 }
			 for(int i:res) {
				 System.out.print(i+" ");
			 }
		}
	}
