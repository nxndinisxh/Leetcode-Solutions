class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        int next = 0;
        int next2 = 0;
        int curi = 0;

        if(n==1) 
            return s.charAt(0) == '0' ? 0 : 1;

        next2 = 1;
        if(s.charAt(n-1)-'0' != 0) next = 1;
        else next = 0; 

        for(int i=n-2; i>=0; i--) {
            int ways = 0;
            if(s.charAt(i)-'0'>=1 && s.charAt(i)-'0'<=9)
                ways += next;
            if(Integer.parseInt(s.substring(i, i+2))>=10 && Integer.parseInt(s.substring(i, i+2))<=26)
                ways += next2;

            curi = ways;
            next2 = next;
            next = curi;

        }
        return curi;
    }
}
