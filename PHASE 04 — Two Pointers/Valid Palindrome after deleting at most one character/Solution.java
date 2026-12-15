class Solution {
    public boolean validPalindrome(String s) {
        int n  = s.length();
        int i = 0, j = n-1;

        while(i <= j){
            char first = s.charAt(i);
            char second = s.charAt(j);

            if(first == second) {
                i++;
                j--;
            }
            else{
                int l1 = i+1,r1 = j;
                while(l1 < r1 && s.charAt(l1) == s.charAt(r1)){
                    l1++;
                    r1--;
                }
                int l2 = i,r2 = j-1;
                while(l2 < r2 && s.charAt(l2) == s.charAt(r2)){
                    l2++;
                    r2--;
                }
                return (l1 >= r1 || l2 >= r2);
            }
        }
        return true;
    }
}