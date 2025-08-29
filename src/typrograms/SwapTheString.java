package typrograms;

public class SwapTheString {
	public static void main(String[] args) {
		String s1 ="vinay";
		String s2 = "chicha";
		System.out.println("before swapping");
		System.out.println("s1--->"+s1);
		System.out.println("s2--->"+s2);
		s1=s1+s2;
		s2=s1.substring(0, 5);
		s1=s1.substring(5);
		System.out.println("after swapping");
		System.out.println("s1--->"+s1);
		System.out.println("s2--->"+s2);
	}
}
