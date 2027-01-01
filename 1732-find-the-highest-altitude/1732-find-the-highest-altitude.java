class Solution {
    public int largestAltitude(int[] gain) {
        int maxGain = 0;
         int prevGain = 0;

        for(int i = 0 ; i < gain.length ; i++){
            int currGain = prevGain + gain[i];
            prevGain = currGain;
            maxGain = Math.max(maxGain,currGain);
        }
        return maxGain;
    }
}