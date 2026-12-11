class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();
        if( n1 > n2) return false;
        int[] a = new int[n2];
        int[] b = new int[n2];
        int id =0;
        for(int i =0;i<n2;i++ ){
            if(id < n1 && s.charAt(id)== t.charAt(i)){
                id++;
            }
            a[i] = id;
        }
        if(id== n1) return true;
        id = n1 - 1;
        for(int i = n2 - 1; i>= 0;i--){
            if(id >= 0 && s.charAt(id)== t.charAt(i)){
                id--;
            }
            b[i] = n1 - 1 - id;
        }
            for(int i =0;i < n2;i++){
                int cp = (i >0 ) ? a[i-1] : 0;
                int cs = (i < n2 -1 ) ? b[i+1] : 0;
                if(cp + cs >= n1 -1){
                    return true;
                }
            }
            return false;
    }
}
