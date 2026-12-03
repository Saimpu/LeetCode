class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
    //    int i = 0;
        List<Integer> f = new ArrayList<>();
        List<Integer> s = new ArrayList<>();
        int[] a = new int[nums.length];
        int c = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]<pivot){
                f.add(nums[i]);
            }else if(nums[i]>pivot){
                s.add(nums[i]);
            }else{
                c++;
            }
        }
        List<Integer> li = new ArrayList<>();
        for(int i = 0;i<f.size();i++){
            li.add(f.get(i));
        }
        for(int i = 0;i<c;i++){
            li.add(pivot);
        }
        for(int i = 0;i<s.size();i++){
            li.add(s.get(i));
        }
        for(int i = 0;i<li.size();i++){
            a[i] = li.get(i);
        }
        return a;

    }
}