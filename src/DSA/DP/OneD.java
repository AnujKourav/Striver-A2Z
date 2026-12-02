package DSA.DP;
import java.util.*;
public class OneD {
    public int solve(int n, int[]dp){
        if(n == 0)return 1;
        if(n == 1)return 1;
        if(dp[n] != -1)return dp[n];
        dp[n] = solve(n-1, dp) + solve(n-2, dp);
        return dp[n];
    }
    public int climbStairs(int n) {
        int[]dp = new int[n+1];
        Arrays.fill(dp, -1);
        return solve(n , dp);
    }

    public int solve(int []ht, int idx, int[]dp){
        if(idx == 0)return 0;
        if(dp[idx] != -1)return dp[idx];
        int a = solve(ht, idx - 1,  dp) + Math.abs(ht[idx] - ht[idx-1]);
        int b = Integer.MAX_VALUE;
        if(idx > 1)b = solve(ht, idx - 2, dp) + Math.abs(ht[idx] - ht[idx-2]);
        return dp[idx] = Math.min(a, b);
    }
    public int frogJump(int[] heights) {
        int dp []= new int[heights.length + 1];
        Arrays.fill(dp,-1);
        return solve(heights, heights.length -1 , dp);
    }

        public static int solve(int []ht, int idx, int k, int[] dp){
            if(idx == ht.length-1)return 0;
            if(dp[idx] != -1)return dp[idx];
            int ans = Integer.MAX_VALUE;
            for(int i=idx+1;i<=idx+k;i++){
                if(i < ht.length){
                    int a = solve(ht, i, k, dp) + Math.abs(ht[idx] - ht[i]);
                    ans = Math.min(ans, a);
                }
            }
            return dp[idx] = ans;
        }
        public static void main(String []arg){
            Scanner sc = new Scanner(System.in);
            int N = sc.nextInt();
            int K = sc.nextInt();
            int []ht = new int[N];
            for(int i=0;i<N;i++){
                ht[i] = sc.nextInt();
            }
            int []dp = new int[N];
            Arrays.fill(dp,-1);
            int ans = solve(ht, 0, K, dp);
            System.out.print(ans);
        }

    public int solve1(int []nums, int idx, int[] dp){
        if(idx == nums.length-1)return nums[idx];
        if(idx >= nums.length)return 0;
        if(dp[idx] != -1)return dp[idx];
        int pick = nums[idx] + solve(nums, idx + 2, dp);
        int notpick = solve(nums, idx + 1, dp);
        return dp[idx] = Math.max(pick ,notpick);
    }
    public int nonAdjacent(int[] nums) {
        int dp[] = new int[nums.length + 1];
        Arrays.fill(dp , -1);
        return solve1(nums, 0, dp);
    }

        public int solveFront(int []money, int idx, int []dp){
            if(idx == 0)return money[idx];
            if(idx < 0)return 0;
            if(dp[idx] != -1)return dp[idx];
            int pick = money[idx] + solveFront(money, idx - 2, dp);
            int notpick = solveFront(money, idx - 1, dp);
            return dp[idx] = Math.max(pick, notpick);
        }
        public int solveLast(int []money, int idx, int []dp){
            if(idx == money.length - 1)return money[idx];
            if(idx >= money.length)return 0;
            if(dp[idx] != -1)return dp[idx];
            int pick = money[idx] + solveLast(money, idx + 2, dp);
            int notpick = solveLast(money, idx + 1, dp);
            return dp[idx] = Math.max(pick, notpick);
        }
        public int houseRobber(int[] money) {
            if(money.length == 1)return money[0];
            int dp[] = new int[money.length + 1];
            Arrays.fill(dp, -1);
            int max1 = solveFront(money, money.length - 2 , dp);
            Arrays.fill(dp, -1);
            int max2 = solveLast(money, 1, dp);
            return Math.max(max1, max2);
        }
}
