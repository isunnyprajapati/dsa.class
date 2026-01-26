package searchingalgorithms.queses;

public class Koko_Eating_Banana {

    static int maxInArray(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i : arr){
            if(i > max) max = i;
        }
        return max;
    }
    static int ceil(float x){
        int y = (int) x;
        if(x == y) return y;
        if(x > y) return y + 1;
        else return y;
    }
    static int timeTaken(int[] arr, int bph){
        int tt = 0;
        for(int i : arr){
            tt = tt + ceil((float) i / bph);
        }
        return tt;
    }
    static int kokoEatingBanana(int[] piles, int t){
        int l = 1, h = maxInArray(piles);
        while(l <= h){
            int mid = (l + h) / 2;
            if(timeTaken(piles,mid) <= t){
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        System.out.println(kokoEatingBanana(piles,8));
    }
}
