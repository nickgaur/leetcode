class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
int res = 0;
        if(x >= 70){
            while(t >= slowRate && x < 100){
                x++;
                t = t-slowRate;
            }
        }
        else{
            while(x < 70 && t >= fastRate){
                x++;
                t = t - fastRate;
            }
            while(t >= slowRate && x < 100){
                x++;
                t = t-slowRate;
            }
        }
        return x;
    }
}