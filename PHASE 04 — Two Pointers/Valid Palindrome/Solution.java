class Solution {
    public boolean isPalinSent(String s) {
        // code here
        int n = s.length();
        int i = 0, j = n-1;
        while(i < j){
            char first = s.charAt(i);
            char second = s.charAt(j);
            
            if(!Character.isLetterOrDigit(first)) i++;
            else if(!Character.isLetterOrDigit(second)) j--;
            else{
                if(Character.toLowerCase(first) != 
                Character.toLowerCase(second)) return false;
                i++;
                j--;
            }
        }
        return true;
    }
}