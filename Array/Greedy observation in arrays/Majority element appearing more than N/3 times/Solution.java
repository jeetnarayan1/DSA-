
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // Code here
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int ele1 = arr[0];
        int ele2 = arr[0];
        int cnt1 = 0,cnt2 = 0;
        for(int ele : arr){
            if(ele1 == ele){
                cnt1++;
            }
            else if(ele2 == ele){
                cnt2++;
            }
            else if(cnt1 == 0){
                ele1 = ele;
                cnt1++;
            }
            else if(cnt2 == 0){
                ele2 = ele;
                cnt2++;
            }
            else {
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0;
        cnt2 = 0;
        for(int ele : arr){
            if(ele == ele1) cnt1++;
            if(ele == ele2) cnt2++;
        }
        if (cnt1 > n / 3) ans.add(ele1);
        if (cnt2 > n / 3 && ele1 != ele2) ans.add(ele2);
        if (ans.size() == 2 && ans.get(0) > ans.get(1)) {
            int temp = ans.get(0);
            ans.set(0, ans.get(1));
            ans.set(1, temp);
        }
        
        return ans;
    }
}
