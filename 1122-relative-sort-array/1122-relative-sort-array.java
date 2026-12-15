class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> freq=new HashMap<>();
        for(int num:arr1){
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }
        int j=0;
        for(int num:arr2){
            int n=freq.get(num);
            for(int i=0; i<n; i++){
                arr1[i+j]=num;
            }
            j+=n;
            freq.remove(num);
        }
        List<Integer> arr=new ArrayList<>();
        for(int num:freq.keySet()){
            int n=freq.get(num);
            for(int i=0; i<n; i++){
                arr.add(num);
            }
        }
        Collections.sort(arr);
        for(int num:arr){
            arr1[j++]=num;
        }
        return arr1;
    }
}