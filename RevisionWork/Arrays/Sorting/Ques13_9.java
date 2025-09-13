package RevisionWork.Arrays.Sorting;

public class Ques13_9 {
    public static void main(String[] args) {
        int[][] mat={{1,1,1,1},{2,2,2,2},{3,3,3,3},{4,4,4,4}};
        int ans=sumRows(mat)+sumCols(mat);
        System.out.println(ans);
    }
    static int sumRows(int[][] mat){
        int maxsum=Integer.MIN_VALUE;
        int n=mat.length;
        for (int i = 0; i <n ; i++) {
            int sum=0;
            for(int j=0;j<mat[i].length;j++){
                sum+=mat[i][j];
            }
            maxsum=Math.max(maxsum,sum);
        }
        return maxsum;
    }
    static int sumCols(int[][] mat){
        int maxsum=Integer.MIN_VALUE;
        int rows=mat.length;
        int cols=mat[0].length;
        for(int i=0;i<cols;i++){
            int sum=0;
            for(int j=0;j<rows;j++){
                sum+=mat[j][i];
            }
            maxsum=Math.max(maxsum,sum);
        }
        return maxsum;
    }
    // nCr
    static int nCr(int n,int r){
        if(r>n) return 0;
        if(r==0||r==n) return 1;
        return nCr(n-1,r-1)+nCr(n-1,r);
    }
    // Dp version of it
    static int nCrDp(int n,int r){
        if(r>n) return 0;
        if(r==0 || r==n) return 1;
        int[][] dp=new int[n+1][r+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=Math.min(i,r);j++){
                if(j==0 || j==i){
                    dp[i][j]=1;
                }else{
                    dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
                }
            }
        }
        return dp[n][r];
    }
    // Magic Board Ques

}
