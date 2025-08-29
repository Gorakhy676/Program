package Arrayprograms;

public class FrequencyInArray {

	public static void main(String[] args) {
		int []a= {1,1,2,2,3,3,4,2,5,6,3,3,7};
		int max=0;
		int val=0;
		
		for(int i=0;i<a.length;i++) {
			int count =0;
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			if(count>max) {
				max=count;
				val=a[i];
			}
		}
		System.out.println(val+"-"+max);

	}

}
