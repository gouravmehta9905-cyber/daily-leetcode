class Solution {
    public int totalFruit(int[] fruits) {
        int lastFruit = -1,secondLastFruit = -1;
        int lastCount = 0;
        int currLen = 0;
        int maxLen = 0;
        for(int fruit : fruits){
            if(fruit == lastFruit || fruit == secondLastFruit) currLen++;
            else currLen = lastCount + 1;

            if(fruit == lastFruit){
                lastCount++;
            }else{
                lastCount = 1;
                secondLastFruit = lastFruit;
                lastFruit  = fruit;
            }
            maxLen = Math.max(maxLen , currLen);
        }
        return maxLen;   
    }
}