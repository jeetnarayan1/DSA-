class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        // ArrayList<Integer> ans = new ArrayList<>();
        // int n = arr.length;
        // for(int i = 0; i < n; i++){
        //     if(arr[i] != 0) ans.add(arr[i]);
        // }
        // for(int i = ans.size()+1; i <= n; i++){
        //     ans.add(0);
        // }
        // for(int i = 0; i<n;i++){
        //     arr[i] = ans.get(i);
        // }
        
        int n = arr.length;
        int j = -1;
        for(int i = 0; i < n; i++){
            if(arr[i] == 0){ 
                j = i;
                break;
            }
        }
        if(j != -1){
            for(int i = j + 1; i < n; i++){
                if(arr[i] != 0){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    j++;
                }
            }
        }
    }
}
