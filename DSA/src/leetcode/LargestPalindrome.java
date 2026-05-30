package leetcode;

public class LargestPalindrome {

	public static int expand(String s,int i,int j) {
		while(i>=0 && j<s.length() && s.charAt(i)==s.charAt(j)) {
			i--;j++;
		}
		return j-i-1;
	}
	
	public static String palindrome(String s) {
		if(s==null || s.isEmpty()) {
			return "";
		}
		int start=0,end=0;
		for(int i=0;i<s.length();i++) {
			int l1=expand(s, i, i);
			int l2=expand(s, i,i+1);
			
			int maxl=Math.max(l1,l2);
			
			if(maxl>end-start)
				{
					start=i-(maxl-1)/2;
					end=i+maxl/2;
				}
			}
			return s.substring(start,end+1);
		
	}
	
	public static void main(String[] args) {
		String str="badad";
		System.out.println("largest palindrome is "+palindrome(str));
	}
}
