package typrograms;

public class PrintVowels {
	public static void main(String[] args) {

		String s= "tester";
		char [] ch = s.toCharArray();
		int count=0;
		for(int i=0; i<ch.length; i++)
		{
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u'
					|| ch[i]=='A' || ch[i]=='E' || ch[i]=='I' || ch[i]=='O' || ch[i]=='U')
			{
		
				System.out.println(ch[i]);
				count++;
			}
		}
		System.out.println("count ---> "+count);
	}
}