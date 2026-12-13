class Solution {
    public String replaceDigits(String s) {
        char ch[] = s.toCharArray();
        int n = ch.length;
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<n;i++){
            if(i%2==0){
                sb.append(ch[i]);
            }
            else{
                int x = ch[i] - '0';
                ch[i] = (char)(ch[i - 1] + x);
                sb.append(ch[i]);
            }
        }
        return sb.toString();
    }
}