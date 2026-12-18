package pp.java;

public class pp {
	public static void main(String[] args) {
		
		for(int i=100;i>0;i--) {
			System.out.println(i);
			
//			 f=2;
//			for(;f<9;f+=3) {
//				System.out.println(f);
//				System.out.println("after loop:"+f);
//		}
				
		}
		System.out.println("____________________________________________________________");
		
		for (int v=1;v<=7;v++) {
			if(v==2)continue;
			if(v==5)break;
			System.out.println(v);
		}	
		System.out.println("____________________________________________________________");
	
		for (int t=0;t<=40;t++) {
			if (t%4==0) {
				System.out.println(t);
			}
			System.out.println("___________________________________________________________");
			
			int e[]= {4,6,8,7,9,6};
			System.out.println(e.length);
			for (int i=0;i<e.length;i++) {
				System.out.println(e[i]);
				
			}
			
		}
			System.out.println("____________________________________________________________");

			int f[]= new int [6];
			System.out.println(f.length);
			f[2]=56;
			f[4]=76;
			
			for (int i=0;i<f.length;i++) {
				System.out.println(f[i]);	
			}
			
			int []marks= {1,34,6,78,9,67};
			int target=78;
			System.out.println(marks.length);
			for(int i=0;i<marks.length;i++) {
				if(marks[i]==target) {
					System.out.println("found it");
					
				}else {
					System.out.println("not found");
					}
			}
			
			int []arr= {12,24,35,46,57,68};
			int size=arr.length;
			for(int i=0;i<size-1;i++) {
				arr[i]=arr[i+1];
			}
			size--;
			for(int i=0;i<size;i++) {
				System.out.println(arr[i]+"  ");
			}
			int []ar= {12,24,35,46,57,68};
			int siz=arr.length;
			for(int i=0;i<size-1;i++) {
				arr[i]=arr[i+1];
			}
			size--;
			for(int i=0;i<size;i++) {
				System.out.println(arr[i]+"  ");
			}
		}
	}


