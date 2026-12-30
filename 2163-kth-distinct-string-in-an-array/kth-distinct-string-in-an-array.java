class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();

        int cnt = 0;
        for(int i = 0; i < arr.length; i++) {
            if(!map.containsKey(arr[i])) map.put(arr[i],1);
            else {
                int fre = map.get(arr[i]);
                map.put(arr[i],fre + 1);
            }
        }

        for ( Map.Entry<String,Integer> entry: map.entrySet()) {
                if(entry.getValue() == 1) cnt++;
                if(cnt == k) return entry.getKey();
        }
        return "";

    }
}