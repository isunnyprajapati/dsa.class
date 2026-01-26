package searchingalgorithms.queses;

public class Square_And_nth_Root_Of {

    //    static int squareRootOf(int x){
//        int l = 0, h = x;
//        int ans = x;
//        while(l <= h){
//            int mid = (l + h) / 2;
//            if(mid * mid == x){
//                return mid;
//            }
//            if (mid * mid > x){
//                ans = mid-1;
//                h = mid - 1;
//            } else{
//                l = mid + 1;
//                ans = mid;
//            }
//        }
//        return ans;
//    }

    static int squareRootOf(int n){
        int l = 1, h = n;
        int ans = 1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(mid * mid <= n){
                ans = mid;
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return ans;
    }

    static int power(int x, int p, int n){
        long pow = 1;
        for(int i = 0; i < p; i++){
            pow *= x;
            if(pow > n) return 2;
        }
        if(pow == n) return 1;
        return 0;

    }
    static int nthRootOf(int n, int r){
        int l = 1, h = n;
        while(l <= h){
            int mid = (l + h) / 2;
            if(power(mid,r,n) == 1) return mid;
            if(power(mid,r,n) == 0){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(squareRootOf(15));
        System.out.println(nthRootOf(10000,4));
    }
}
