class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int left = 0;
        int right = 0;
        int underscore = 0;

        for(int i=0; i<moves.length(); i++) {
            int dir = moves.charAt(i);
            if(dir == 'L') {
                left++;
            } else if(dir == 'R') {
                right++;
            } else {
                underscore++;
            }
        }

        return Math.abs(right - left) + underscore;
    }
}