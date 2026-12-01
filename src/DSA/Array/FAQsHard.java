package DSA.Array;
import java.util.*;
public class FAQsHard {
    public List<Integer> majorityElementTwo(int[] nums) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i]))map.put(nums[i] ,1);
            else map.put(nums[i],map.get(nums[i]) +1);
            if(map.get(nums[i]) == nums.length/3 +1)list.add(nums[i]);
        }
        return list;
    }
    public int[] findMissingRepeatingNumbers(int[] nums) {
        int sum = 0;
        int rep = 0;
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                sum = sum + nums[i];
            }
            else{
                rep = nums[i];
            }
        }
        int mis = n*(n+1)/2 - sum;
        return new int[]{rep,mis};
    }
    public long numberOfInversionsTLE(int[] nums) {
        long count = 0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i] > nums[j])count++;
            }
        }
        return count;
    }
    public long merge(int []nums, int l, int m, int r){
        int n1 = m - l + 1;
        int n2 = r - m;
        int []left = new int[n1];
        int []right = new int[n2];
        for(int i=0;i<n1;i++){
            left[i] = nums[i+l];
        }
        for(int j=0;j<n2;j++){
            right[j] = nums[m+1+j];
        }
        long res = 0;
        int i = 0;
        int j = 0;
        int k = l;
        while(i < n1 && j < n2){
            if(left[i] <= right[j]){
                nums[k] = left[i];
                k++;
                i++;
            }
            else{
                nums[k] = right[j];
                j++;
                k++;
                res = res + (n1-i);
            }
        }
        while(i < n1){
            nums[k] = left[i];
            k++;
            i++;
        }
        while(j < n2){
            nums[k] = right[j];
            k++;
            j++;
        }
        return res;
    }
    public long Inv(int []nums, int l, int r){
        long res = 0;
        if(l<r){
            int m = l+(r-l)/2;
            res = res + Inv(nums,l,m);
            res = res + Inv(nums,m+1,r);
            res = res + merge(nums,l,m,r);
        }
        return res;
    }
    public long numberOfInversions(int[] nums) {
        return Inv(nums,0,nums.length-1);
    }

    public int merge1(int []nums, int l, int m, int r){
        int n1 = m-l+1;
        int n2 = r-m;
        int left[] = new int[n1];
        int right[] = new int[n2];
        for(int i=0;i<n1;i++)left[i] = nums[i+l];
        for(int j=0;j<n2;j++)right[j] = nums[m+1+j];
        int res = 0;
        int j = 0;
        for(int i=0;i<n1;i++){
            while(j < n2 && (long)left[i] > 2L * right[j])j++;
            res = res + j;
        }
        int i = 0;
        j = 0;
        int k = l;
        while(i<n1 && j < n2){
            if(left[i] <= right[j])nums[k++] = left[i++];
            else nums[k++] = right[j++];
        }
        while(i < n1)nums[k++] = left[i++];
        while(j<n2)nums[k++] = right[j++];
        return res;
    }
    public int revPairs(int nums[] , int l, int r){
        int ans = 0;
        if(l<r){
            int m = l+(r-l)/2;
            ans = ans + revPairs(nums,l,m);
            ans = ans + revPairs(nums,m+1,r);
            ans = ans + merge1(nums,l,m,r);
        }
        return ans;
    }
    public int reversePairs(int[] nums) {
        return revPairs(nums,0,nums.length-1);
    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = n-1;
        int i = m-1;
        int k = m+n-1;
        while(i >=0 && j >= 0){
            if(nums1[i] >= nums2[j]) nums1[k--] = nums1[i--];
            else if(nums1[i] < nums2[j])nums1[k--] = nums2[j--];
        }
        while(j >= 0){
            nums1[k--] = nums2[j--];
        }
    }

    public int maxProduct(int[] nums) {
        if(nums.length == 1)return nums[0];
        int max = Integer.MIN_VALUE;
        int pre = 1;
        int suff = 1;
        for(int i=0;i<nums.length;i++){
            if(pre == 0)pre = 1;
            if(suff == 0)suff = 1;
            pre = pre * nums[i];
            suff = suff * nums[nums.length - i -1];
            max = Math.max(suff,max);
            max = Math.max(pre, max);
        }
        return max;
    }

    public void mergeSorted(int[] nums1, int m, int[] nums2, int n) {
        int j = n-1;
        int i = m-1;
        int k = m+n-1;
        while(i >=0 && j >= 0){
            if(nums1[i] >= nums2[j]) nums1[k--] = nums1[i--];
            else if(nums1[i] < nums2[j])nums1[k--] = nums2[j--];
        }
        while(j >= 0){
            nums1[k--] = nums2[j--];
        }
    }
}
