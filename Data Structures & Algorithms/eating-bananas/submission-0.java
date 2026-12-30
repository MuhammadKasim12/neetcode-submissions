class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Implement logic here
        int minSpeed =1;
        int maxSpeed= Arrays.stream(piles).max().getAsInt();

        while(minSpeed<=maxSpeed){
            int midSpeed=minSpeed+(maxSpeed-minSpeed)/2;
            System.out.println("checking maxSpeed- minspeed" +midSpeed);
            long totalHours=0;
            for(int i=0;i<piles.length;i++){
                totalHours += (long) Math.ceil((double) piles[i] / midSpeed);
            }
            if(totalHours<=h){
                maxSpeed=midSpeed-1;
            }
            else{
                minSpeed=midSpeed+1;
            }
        }
        return minSpeed;
    }
}
