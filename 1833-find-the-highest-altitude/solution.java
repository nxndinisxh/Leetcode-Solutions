class Solution {
    public int largestAltitude(int[] gain) {
        int highestAltitude=0;
        int curr=0;
        for(int i=0; i<gain.length; i++) {
            curr = gain[i]+curr;
            if(curr>highestAltitude)
                highestAltitude = curr;
        }

        return highestAltitude;
    }
}
