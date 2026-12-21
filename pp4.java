package pp.java;



public class pt3 {
	public static void main(String[] args) {
//		int n=3;
//		int a=1;
//		for(int row=0;row<n;row++) {
//			for(int col=0;col<=row;col++) {
//				System.out.print(a++);
//			}
//			System.out.println();
//		}
//		System.out.println("n=3");
//		int v=3;
//		int t=1;
//		for(int row=0;row<v;row++) {
//			for(int col=0;col<=row;col++) {
//				int b=row+1;
//				System.out.print(b +" ");
//					
//			}
//			System.out.println();
//		}
//		int y=4;
//		int t=1;
//		System.out.println("n=4");
//		for(int row=0;row<y;row++) {
//			for(int col=0;col<=row;col++) {
//				int z=row+1;
//				System.out.print(z +" ");
//					
//			}
//			System.out.println();
//		}
//		
//		double a=7.4;
//		int b=(int)a;
//		System.out.println(b);
//		
//		double c=125.4;
//		byte e=(byte)c;
//		System.out.println(e);
//		
//		float aa=7.4f;
//		int bb=(int)aa;
//		System.out.println(bb);
//		
//	}
//	int arr[]= {12,34,56,78,90,32,98};
//	int min=arr[0];
//	System.out.println("inti min"+min);
//	for(int i=1;i<arr.length;i++) {
//		if(arr[i]<min) {
//			min=arr[i];
//			
//		}
//	}
//	System.out.println(min);
//	
//	int ar[]= {12,34,56,78,90,32,98};
//	int largest=0;
//	int sec_largest=0;
//	int tl=0;
//	int fl=0;
//	
//	
//	for(int i=1;i<ar.length;i++) {
//		if(arr[i]>largest){
//			largest=arr[i];	
//			}
//		}
//	for(int i=0;i<arr.length;i++) {
//		if(sec_largest<arr[i] && arr[i]<largest) {
//			sec_largest=arr[i];
//		}
//		
//	}
//	for(int i=0;i<arr.length;i++) {
//		if(tl<arr[i] && arr[i]<sec_largest) {
//			tl=arr[i];
//	
//		}
//		}
//	for(int i=0;i<arr.length;i++) {
//		if(fl<arr[i] && arr[i]<tl) {
//			fl=arr[i];
//		}
//		}
//	
//	System.out.println("largest:"+largest);
//	System.out.println("sec_largest:"+sec_largest);
//	System.out.println("third_largest:"+tl);
//	System.out.println("fourth_largest:"+fl);
//		}
//	}
//		int arr1[]= {24,54,67};
//		int arr2[]= {45,76,78};
//		int size=arr1.length+arr2.length;
//		
//		int arr3[]=new int[size];
//		for(int i=0;i<arr1.length;i++) {
//			arr3[i]=arr1[i];		
//		}
//		for(int i=0;i<arr2.length;i++) {
//			arr3[i+arr1.length]=arr2[i];
//		}	
//		for(int i=0;i<arr3.length;i++) {
//			System.out.print(arr3[i]+" ");
//		}
//		
//		int a=10;
//		int b=12;
//		int temp=a;
//		a=b;
//		b=temp;
//		System.out.println(a);
//		System.out.println(b);
//		 
//		int aa=10;
//		int bb=12;
//		aa=aa^bb;
//		bb=aa^bb;
//		aa=aa^bb;
//		System.out.println(aa);
//		System.out.println(bb);
//		
//		int arr11[]= {12,14,56,14,12};
//		int arr21[]=new int[arr11.length];
//		int p=0;
//		int c=0;
//		 for(int i=arr11.length-1;i>=0;i--) {
//			 arr21[p++]=arr11[i];
//		 }
//		 for(int j=0;j<arr11.length;j++) {
//			 if(arr11[j] != arr21[j]) {
//				 c=1;
//			 }
//		 }
//		 if(c==0) {
//			 System.out.println("palindrom");
//		 }
//		 else {
//			 System.out.println("not palindrom");	 
//		 }
//
//			int ar1[]= {12,14,56,14,13};
//			int ar2[]=new int[ar1.length];
//			int pp=0;
//			int cc=0;
//			 for(int i=ar1.length-1;i>=0;i--) {
//				 ar2[pp++]=ar1[i];
//			 }
//			 for(int j=0;j<ar1.length;j++) {
//				 if(ar1[j] != ar2[j]) {
//					 cc=1;
//				 }
//			 }
//			 if(cc==0) {
//				 System.out.println("palindrom");
//			 }
//			 else {
//				 System.out.println("not palindrom");
//			 }
			 
			 int rou[]= {6,4,5,6,7};
			 int temp=rou[0];
			 for(int i=0;i<rou.length-1;i++) {
				 rou[i]=rou[i+1]; 
			 }
			 rou[rou.length-1]=temp;
			 for(int i=0;i<rou.length;i++) {
				 System.out.print(rou[i]+" ");
			 }
			 
		}
	}
