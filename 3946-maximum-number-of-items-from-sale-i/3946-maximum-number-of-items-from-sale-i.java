class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, min = Integer.MAX_VALUE;
        for(int[] i : items) 
            min = Math.min(min,i[1]);
        int[] a = new int[n];
        for(int i =0;i<n;i++){
            int c=0,  f = items[i][0];
            for(int j =0;j<n;j++){
                if(i !=j && items[j][0]%f==0) c++;
            }
            a[i] = 1 + c;
        }
        int b[] = new int[budget +1];
        Arrays.fill(b,-1);
        b[0]=0;
        for(int i =0;i<n;i++){
            int p = items[i][1];
            int v = a[i];
            for(int k = budget; k>= p;k--){
                if(b[k-p]!= -1){
                    int can = b[k-p] + v;
                    if(can > b[k]) b[k]= can;
                }
                
            }
        }
        int ans =0;
        for(int i =0;i<=budget;i++){
            if(b[i] != -1){
                int tot = b[i] + (budget -i)/min;
                if(tot > ans) ans =  tot;
            }
        }
        
        return ans;
    }
}