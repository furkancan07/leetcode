class Solution {
    public int arrangeCoins(int n) {
      //  1 3 6 10 15 21
      int result=0;
      while(n>result){
        result++;
        n-=result;
      }
      return result;
    }
}