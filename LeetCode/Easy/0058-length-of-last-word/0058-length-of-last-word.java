class Solution {
    public int lengthOfLastWord(String st) {
        String s = st.trim();
        int n = s.length();
        int len = 0;

        for(int i = n-1;i>=0;i--){
            if(s.charAt(i)!=' '){
                len++;
            }
            else{
                break;
            }
        }
        return len;
    }
}