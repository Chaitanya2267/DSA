// 735. Asteroid Collision

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        ArrayList<Integer> survivors = new ArrayList<>();

        for(int asteroid : asteroids) {
            if(asteroid > 0) { survivors.add(asteroid); }
            else {
                int currsize = Math.abs(asteroid);
                boolean destroyed = false;

                while(!survivors.isEmpty() && survivors.get(survivors.size() - 1) > 0){
                    int topIndex = survivors.size() - 1;
                    int topsize = Math.abs(survivors.get(topIndex));

                    if(topsize < currsize) { survivors.remove(topIndex); }
                    else {
                        if(topsize == currsize) { survivors.remove(topIndex); }
                        destroyed = true;
                        break;
                    }
                }
                if(!destroyed) { survivors.add(asteroid); }
            }
        }
        int[] ans = new int[survivors.size()];
        for(int i = 0; i < survivors.size(); i++) {
            ans[i] = survivors.get(i);
        }
        return ans;
    }
}
