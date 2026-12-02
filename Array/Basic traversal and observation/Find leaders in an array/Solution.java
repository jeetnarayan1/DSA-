class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer> lead = new ArrayList<Integer>();
        int n = arr.length;
        int maxi = arr[n-1];
        lead.add(maxi);
        for(int i = n-2; i >= 0; i--){
            if(arr[i] >= maxi){
                maxi = arr[i];
                lead.add(maxi);
            }
        }
        Collections.reverse(lead);
        return lead;
    }
}
