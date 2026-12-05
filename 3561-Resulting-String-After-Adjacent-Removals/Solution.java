class Solution {
    public String resultingString(String s) {
        if(s.length() < 2){
            return s;
        }
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        for(int i = 0; i < sb.length() - 1; i++){
            if(Math.abs(sb.charAt(i) - sb.charAt(i+1)) == 1 || Math.abs(sb.charAt(i) - sb.charAt(i+1)) == 25){
                sb.deleteCharAt(i+1);
                sb.deleteCharAt(i);  
                if(i == 0){
                    i--;
                }else{
                    i -= 2;
                }
            } 
            
        }
        return sb.toString();
    }
}