class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans = "";
        int n = arr.length;
        int diff = 0;
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for(int i = 0; i < n; i++){
            if(map.get(arr[i]) == 1){
                diff++;
                if(diff == k){
                    return arr[i];
                }
            }
        }
        return "";
    }
}