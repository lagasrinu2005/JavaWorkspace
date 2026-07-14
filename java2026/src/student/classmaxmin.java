package student;

public class classmaxmin{

	public static void main(String[] args) {
		int[]arr= {10,20,30,40,50};
		int max=arr[0];
		int secondmax=arr[0];
		int min=arr[0];
		int secondmin=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max){
			
				secondmax=max;
				max=arr[i];
				}
			if(arr[1]<min) {
				secondmin=min;
				min=arr[1];
			}
		}
		System.out.println("secondmax");
	}
}
	
			

