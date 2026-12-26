class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> res = new ArrayList<>();
        int[] ans = new int[100+1];
        for(int i=0;i<bulbs.size();i++){
            ans[bulbs.get(i)]++;
        }
        for(int j=0;j<ans.length;j++){
            if(ans[j]%2==1){
                res.add(j);
            }
        }
        return res;

        
    }
}