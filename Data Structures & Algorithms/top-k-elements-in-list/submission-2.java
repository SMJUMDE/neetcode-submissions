class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;

        // int [] res= new int [k];
        // int index=0;
        // Map<Integer, Integer> map = new HashMap();
        // for(int i=0; i<n; i++){
        //     map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        // }

        // for(Map.Entry<Integer, Integer> entry: map.entrySet()){
        //     if(entry.getValue()>=k){
        //      res[index]=entry.getKey();
        //      index++;
        //     }
        // }

        // return res;

        List<Integer> list= Arrays.stream(nums).boxed().collect(Collectors.groupingBy(e->e, Collectors.counting())).entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).limit(k).map(e->e.getKey()).collect(Collectors.toList());

        int [] arr= list.stream().mapToInt(Integer::intValue).toArray();

        return arr;
    }
}
