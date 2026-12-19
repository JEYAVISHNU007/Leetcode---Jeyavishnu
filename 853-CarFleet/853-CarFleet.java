// Last updated: 19/12/2026, 21:39:31
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int res=0;  //store the no of fleets
        double [] timeArr=new double[target];   //each position to reach the target
        for(int i=0;i<position.length;i++){   //calculate time taken by each car
            timeArr[position[i]]=(double)(target-position[i])/speed[i];  //Time=dist/speed 
        }
        //Traverse from nearest car to farthest car
        double prev=0.0;  
        for(int i=target-1;i>=0;i--){
            double cur=timeArr[i];  //compare time
        
            if(cur > prev){   //curr car times
               prev=cur;
               res++;
        }
    }
    return res;
}
}

