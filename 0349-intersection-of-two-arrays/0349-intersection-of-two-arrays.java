import java.util.*; 
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) 
    {
        HashMap <Integer , Integer> map1 = new HashMap<>();
        HashMap <Integer,Integer> map2 = new HashMap<>();

        for(int i=0;i<nums1.length;i++)
        {
            map1.put(nums1[i],map1.getOrDefault(nums1[i],0)+1);
        }

        for(int i=0;i<nums2.length;i++)
        {
            map2.put(nums2[i],map2.getOrDefault(nums2[i],0)+1);
        }

        int r[] =new int[nums1.length];
        int index=0;
        int count=0;
        for(int i : map2.keySet())
        {
            if(map1.containsKey(i))
            {
                r[index]=i;
                index++;
                count++;
            }
        }

        int res[] = new int[count];
        for(int i=0;i<r.length;i++)
        {
            if(r[i]!=0)
            {
                res[i]=r[i];
            }
        }
        return res;
    }
}