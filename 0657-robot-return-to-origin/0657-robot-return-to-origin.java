class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0;
        int y = 0;

        for(int i=0; i<moves.length(); i++) {
            char dir = moves.charAt(i);
            if(dir == 'U') {
                y++;
            } else if(dir == 'D') {
                y--;
            } else if (dir == 'L') {
                x--;
            } else if(dir == 'R') {
                x++;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        if((float)Math.sqrt(X2 + Y2) == 0) {
            return true;
        }
        return false;
    }
}