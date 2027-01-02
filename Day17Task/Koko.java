public class Koko{
    public int minEatingSpeed(int[] piles,int h){
        int left=1;
        int right=0;
        for(int pile:piles){
            right=Math.max(right,pile);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            long hours=0;
            for(int pile:piles){
                hours+=(pile+(long)mid-1)/mid;
            }
            if(hours<=h){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
    public static void main(String[]args){
        Koko obj=new Koko();
        int piles[]={30,11,23,4,20};
        int h=5;
        int result=obj.minEatingSpeed(piles,h);
        System.out.println(result);
    }
}