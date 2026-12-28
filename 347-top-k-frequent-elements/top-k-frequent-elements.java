import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;


// USING HEAP

class Pair implements Comparable<Pair>{
    int val;
    int freq;

    public Pair(int val, int freq){
        this.val = val;
        this.freq=freq;
    }

    public int compareTo(Pair pair){
        return this.freq - pair.freq;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int num: map.keySet()){
            pq.add(new Pair(num, map.get(num) ) );
            if(pq.size()>k) pq.poll();
        }

        int[] ans= new int[k];
        int i=0;
        while(!pq.isEmpty()){
            ans[i++] = pq.poll().val;
        }

        return ans;

// WORKING - NOT USING HEAP

        // HashMap<Integer, Integer> map=new HashMap<>();
        // for(int i=0; i<nums.length; i++){
        //     map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        // }

        // int[] arr=new int[map.size()];
        // int j=0;
        // for(Integer i: map.values())
        //     arr[j++]=i;

        // Arrays.sort(arr);
        // HashSet<Integer> set=new HashSet<>();
        // for(int i=arr.length-1; i>=arr.length-k; i--){
        //     set.add(arr[i]);
        // }

        // int[] ans=new int[k];
        // j=0;
        // for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            
        //     if(set.contains(entry.getValue())){
        //         ans[j++]=entry.getKey();
        //     }
        // }    
        // return ans;
    }
}