package DSA.DP;
import java.util.*;
public class TwoD {
    public int solve(int[][]mat, int day, int last, int[][]dp){
        if(day == 0){
            int max = 0;
            for(int i=0;i<3;i++){
                if(i != last){
                    max = Math.max(max, mat[0][i]);
                }
            }
            return max;
        }
        if(dp[day][last] != -1)return dp[day][last];
        int max = 0;
        for(int i=0;i<3;i++){
            if(i != last){
                int curr = mat[day][i] + solve(mat, day-1, i, dp);
                max = Math.max(curr ,max);
            }
        }
        return dp[day][last] = max;
    }
    public int ninjaTraining(int[][] matrix) {
        int [][]dp = new int[matrix.length][4];
        for(int i=0;i<matrix.length;i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(matrix, matrix.length-1, 3, dp);
    }

    public int solve(int m, int n, int[][]dp){
        if(m == 0 && n == 0)return 1;
        if(m < 0 || n < 0)return 0;
        if(dp[m][n] != -1)return dp[m][n];
        int up = solve(m-1, n, dp);
        int left = solve(m, n-1, dp);
        return dp[m][n] = up + left;
    }
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(m-1, n-1, dp);
    }

    public int solve1(int [][]mat, int i, int j, int [][]dp){
        if(i == mat.length -1 && j == mat[0].length-1)return 1;
        if(i >= mat.length || j >= mat[0].length)return 0;
        if(mat[i][j] == 1)return 0;
        if(dp[i][j] != -1)return dp[i][j];
        int right = solve(mat, i, j+1, dp);
        int bottom = solve(mat, i+1, j, dp);
        return dp[i][j] = bottom + right;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int [][]dp = new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int i=0;i<obstacleGrid.length;i++){
            Arrays.fill(dp[i],-1);
        }
        if(obstacleGrid[obstacleGrid.length-1][obstacleGrid[0].length -1 ] == 1)return 0;
        return solve1(obstacleGrid ,0, 0, dp);
    }

    public int solve2(int [][]mat, int i, int j, int [][]dp){
        if(j < 0 || j >= mat[0].length)return Integer.MAX_VALUE;
        if(i == mat.length - 1)return mat[i][j];
        if(dp[i][j] != -1)return dp[i][j];
        int left = solve2(mat, i+1, j-1, dp);
        int bottom = solve2(mat, i+1, j,dp);
        int right = solve2(mat, i+1, j+1,dp);
        return dp[i][j] = mat[i][j] + Math.min(bottom, Math.min(left, right));
    }
    public int minFallingPathSum(int[][] matrix) {
        int ans = Integer.MAX_VALUE;
        int [][]dp = new int[matrix.length][matrix[0].length];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        for(int i=0;i<matrix[0].length;i++){
            ans = Math.min(ans ,solve2(matrix, 0, i,dp));
        }
        return ans;
    }

    public int solve3(int[][]triangle, int i, int j, int [][]dp){
        if(i == triangle.length - 1)return triangle[i][j];
        if(dp[i][j]!=-1)return dp[i][j];
        int bottom = solve3(triangle, i+1, j, dp);
        int right = solve3(triangle, i+1, j+1, dp);
        return dp[i][j] = triangle[i][j]+ Math.min(bottom, right);
    }
    public int minTriangleSum(int[][] triangle) {
        int[][]dp = new int[triangle.length][triangle.length];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve3(triangle, 0, 0, dp);
    }
}
