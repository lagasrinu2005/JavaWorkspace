package student;

public class target  {

	public static void main(String[] args) {
	int[] arr= {2,8,7,3,6,4};
	int target=10;
	for(int i=0; i<arr.length; i++) {
		for(int j=i+1;j<arr.length;j++) {
			int sum=arr[i]+arr[j];
			if(sum==target){
				System.out.println(arr[i]+" , "+arr[j]);
			}	
		}
	}
			
	}

}



