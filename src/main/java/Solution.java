class Solution {
    public int[] getNoZeroIntegers(int n) {
        int a = 1;
        for(; a < n; a++){
            if(!hasZero(a) && !hasZero(n - a)) {
                break;
            }
        }

        return new int[]{ a, n - a};

    }
    boolean hasZero (int n ){
        String str = n + "";
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == '0'){
                return true;
            }
        }
        
        return false;
    }
}
