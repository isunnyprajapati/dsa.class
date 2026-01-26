package searchingalgorithms;

import java.util.Arrays;

public class BinarySearchQueses {

    static int[] occurrences(int[] arr, int target){
        int idx = -1;
        int first = firstOccurrence(arr, target, 0, arr.length - 1, idx);
        if(first == -1) return new int[] {-1, -1};
        return new int[] {first, lastOccurrence(arr, target, 0, arr.length - 1, idx)};

        //-->> Another method using upper & lower bound;

//        int lb = lowerBound(arr,target,0,arr.length-1,-1);
//        if(lb == -1 || arr[lb] != target) return new int[] {-1, -1};
//        return new int[] {lb, upperBound(arr,target,0,arr.length-1,-1)};
    }
    static int lastOccurrence(int[] arr, int target, int l, int h, int idx) {
        if(l > h) return idx;
        int mid = (l + h) / 2;
        if(arr[mid] == target){
            idx = mid;
            return lastOccurrence(arr, target, mid + 1, h, idx);
        }
        else if(arr[mid] > target){
            return lastOccurrence(arr, target, l, mid - 1, idx);
        }
        else if(arr[mid] < target){
            return lastOccurrence(arr, target, mid + 1, h, idx);
        }
        return idx;
    }
    static int firstOccurrence(int[] arr, int target, int l, int h, int idx) {
        if (l > h) return idx;
        int mid = (l + h) / 2;
        if (arr[mid] == target) {
            idx = mid;
            return firstOccurrence(arr, target, l, mid - 1, idx);
        } else if (arr[mid] > target) {
            return firstOccurrence(arr, target, l, mid - 1, idx);
        } else if (arr[mid] < target) {
            return firstOccurrence(arr, target, mid + 1, h, idx);
        }
        return idx;
    }

    static int floorInArray(int[] arr,int x){
        int low = 0, high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            // maybe an answer
            if (arr[mid] <= x) {
                ans = arr[mid];
                //look for smaller index on the left
                low = mid + 1;
            } else {
                high = mid - 1; // look on the right
            }
        }
        return ans;
    }

    static int ceilInArray(int[] arr, int x){
        int low = 0, high = arr.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            // maybe an answer
            if (arr[mid] >= x) {
                ans = arr[mid];
                //look for smaller index on the left
                high = mid - 1;
            } else {
                low = mid + 1; // look on the right
            }
        }
        return ans;
    }

    static int upperBound(int[] arr, int target, int l, int h, int ans) {
        if (l == h) return ans;
        int mid = (l + h) / 2;
        if (arr[mid] <= target) {
            ans = mid;
            return upperBound(arr, target, mid + 1, h, ans);
        } else {
            return upperBound(arr, target, l, mid - 1, ans);
        }
    }

    static int lowerBound(int[] arr, int target, int l, int h, int ans){
        if (l == h) return ans;
        int mid = (l + h) / 2;
        if (arr[mid] >= target) {
            ans = mid;
            return lowerBound(arr, target, l, mid - 1, ans);
        } else {
            return lowerBound(arr, target, mid + 1, h, ans);
        }
    }

    static int countOccurrenceOfANumber(int[] arr, int x) {
        int first = firstOccurrence(arr,x,0,arr.length-1,-1);
        if(first == -1) return 0;
        int last = lastOccurrence(arr,x,0,arr.length-1,-1);
        return last - first + 1;
    }

    static int searchInRotatedArray(int[] arr, int target){
        int l = 0, h = arr.length-1, idx = -1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(arr[mid] == target) return mid;
            if(arr[l] <= arr[mid]) {
                if(arr[l] <= target && target <= arr[mid]) {
                    h = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if(arr[mid] <= target && target <= arr[h]){
                    l = mid + 1;
                } else {
                    h = mid - 1;
                }
            }
        }
        return idx;
    }

    static int searchInRotatedArrayWithDuplicates(int[] arr, int target){
        int l = 0, h = arr.length-1, idx = -1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(arr[mid] == target) return mid;
            if (arr[l] == arr[mid] && arr[mid] == arr[h]) {
                l++; h--;
                continue;
            }
            if(arr[l] <= arr[mid]) {
                if(arr[l] <= target && target <= arr[mid]) {
                    h = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if(arr[mid] <= target && target <= arr[h]){
                    l = mid + 1;
                } else {
                    h = mid - 1;
                }
            }
        }
        return idx;
    }

    static int minimumInRotatedSortedArray(int[] arr){
        int l = 0, h = arr.length-1, min = Integer.MAX_VALUE;
        while(l <= h){
            int mid = (l + h) / 2;
            // if search space is already sorted
            // then arr[l] is smaller in that search space;;;
            if (arr[l] <= arr[h]) {
                if(arr[l] <= min) return arr[l];
            }
            // condition for duplicate elements;
            if (arr[l] == arr[mid] && arr[mid] == arr[h]) {
                l++; h--;
                continue;
            }
            if(arr[l] <= arr[mid]){
                if(arr[l] <= min) min = arr[l];
                l = mid + 1;
            } else {
                if(arr[mid] <= min) min = arr[mid];
                h = mid - 1;
            }
        }
        return min;
    }

    static int numberOfRotationInArray(int[] arr){
        int l = 0, h = arr.length-1, min = Integer.MAX_VALUE, minidx = -1;
        while(l <= h){
            int mid = (l + h) / 2;
            // if search space is already sorted
            // then arr[l] is smaller in that search space;;;
            if (arr[l] <= arr[h]) {
                if(arr[l] <= min) return l;
            }
            // condition for duplicate elements;
            if (arr[l] == arr[mid] && arr[mid] == arr[h]) {
                l++; h--;
                continue;
            }
            if(arr[l] <= arr[mid]){
                if(arr[l] <= min) minidx = l;
                l = mid + 1;
            } else {
                if(arr[mid] <= min) minidx = mid;
                h = mid - 1;
            }
        }
        return minidx;
    }

    static int singleElementInSortedArray(int[] arr){
        int l = 0, h = arr.length-1;
        int ans = Integer.MIN_VALUE;
        if(arr.length == 1) return arr[0];
        while(l <= h){
            int  mid = (l + h) / 2;
            // condition for 1st index;;
            if(mid == 0 && arr[mid] != arr[mid+1]){
                ans = arr[mid];
                return arr[mid];
            }
            // condition for last index;;
            if(mid == arr.length-1 && arr[mid] != arr[mid-1]){
                ans = arr[mid];
                return arr[mid];
            }
            // conditions for target element;;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                ans = arr[mid];
                return arr[mid];
            }
            if((mid % 2 != 0 && arr[mid] == arr[mid-1]) || (mid % 2 == 0 && arr[mid] == arr[mid+1])){
                // we are at left and should go to right;;
                l = mid + 1;
            } else {
                // we are at right and should go to left;;
                h = mid - 1;
            }
        }
        return ans;
    }

    static int singleElementInSortedArrayOptimised(int[] arr){
        int l = 1, h = arr.length-2;
        int ans = Integer.MIN_VALUE;
        if(arr.length == 1) return arr[0];
        // edge case for first index;;
        if(arr[0] != arr[1]){
            ans = arr[0];
            return arr[0];
        }
        // edge case for last index;;
        if(arr[arr.length-1] != arr[arr.length-2]){
            ans = arr[arr.length-1];
            return arr[arr.length-1];
        }
        while(l <= h){
            int  mid = (l + h) / 2;
            // conditions for target element;;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                ans = arr[mid];
                return arr[mid];
            }
            if((mid % 2 != 0 && arr[mid] == arr[mid-1]) || (mid % 2 == 0 && arr[mid] == arr[mid+1])){
                // we are at left and should go to right;;
                l = mid + 1;
            } else {
                // we are at right and should go to left;;
                h = mid - 1;
            }
        }
        return ans;
    }

    static int peakElement(int[] arr){
        int l = 1, h = arr.length-2;
        int peak = Integer.MAX_VALUE;
        // case when array length is one(1);;
        if(arr.length == 1) return arr[0];
        // case for 1st index;;
        if(arr[0] > arr[1]){
            return arr[0];
        }
        // case for last index;;
        if(arr[arr.length-1] > arr[arr.length-2]){
            return arr[arr.length-1];
        }
        while(l <= h){
            int mid = (l + h) / 2;
            // case for target element;;
            if(arr[mid-1] < arr[mid] && arr[mid] > arr[mid+1]){
                peak = arr[mid];
                return arr[mid];
            }
            // conditions for elimination;;
            if(arr[mid-1] <= arr[mid] && arr[l] <= arr[mid]){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return peak;
    }

    static int squareRootOf(int n){
        int l = 1, h = n;
//        int ans = 1; // is redundant
        while(l <= h){
            int mid = (l + h) / 2;
            if((long) mid * mid <= n){
//                ans = mid; // is redundant;;
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return h;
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

    public static int maxInArray(int[] arr){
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

    static int minInArray(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int i : arr){
            if(i < min){
                min = i;
            }
        }
        return min;
    }
    static int possibility(int[] arr, int days, int flowersPerBouquet){
        int count = 0, bouquet = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= days){
                count++;
            } else {
                bouquet += count / flowersPerBouquet;
                count = 0;
            }
        }
        bouquet += count / flowersPerBouquet;
        return bouquet;
    }
    static int bouquetsInMinimumDays(int[] bloomDays, int bouquets, int flowersPerBouquet){
        int l = minInArray(bloomDays), h = maxInArray(bloomDays);
        if(bloomDays.length < (bouquets * flowersPerBouquet)) return -1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(possibility(bloomDays,mid,flowersPerBouquet) >= bouquets){
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    static int threshold(int[] arr, int div){
        int thres = 0;
        for(int i : arr){
            thres = thres + ceil((float) i / div);
        }
        return thres;
    }
    static int smallestDivisorGivenAThreshold(int[] arr, int threshold){
        int l = 1, h = maxInArray(arr), ans = -1;
        if(arr.length > threshold) return -1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(threshold(arr,mid) <= threshold){
                ans = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    static int days(int[] weights,  int capacity){
        int days = 1, load = 0;
        for(int i : weights){
            if(load + i > capacity){
                days++; load = i;
            } else {
                load += i;
            }
        }
        return days;
    }
    public static int sumOfElementsOfArray(int[] arr){
        int sum = 0;
        for(int i : arr){
            sum += i;
        }
        return sum;
    }
    static int capacityToShipPackagesWithinDDays(int[] weights, int days){
        int l = maxInArray(weights), h = sumOfElementsOfArray(weights);
        while(l <= h){
            int mid = (l + h) / 2;
            if(days(weights,mid) <= days){
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    static int kthMissingPositiveNumber(int[] arr, int kth){
        int l = 0, h = arr.length-1;
        while(l <= h){
            int mid = (l + h) / 2;
            if((arr[mid] - (mid + 1)) < kth){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        // solving return statement->> arr[h] + (kth - (arr[h] - (h + 1)))
        // -> arr[h] + kth - arr[h] + h + 1
        // -> kth + h + 1 {here h + 1 is simply l by index pointing 1 step ahead}
        // -> l + kth
        return l + kth;
    }

    static boolean canWePlaceCows(int[] stallsCoordinates, int noOfCows, int minDist){
        int cowPlaced = 1; int count = 0;
        for(int i = 0, j = 1; j < stallsCoordinates.length; j++){
            if(cowPlaced == noOfCows) {
                break;
            }
            if(stallsCoordinates[j] - stallsCoordinates[i] >= minDist){
                cowPlaced++;
                i = j;
            }
            count++;
        }
        System.out.println(count);
        if(noOfCows != cowPlaced) return false;
        else return true;
    }
    static int aggressiveCows(int[] stallsCoordinates, int noOfCows){
        //int l = minInArray(stallsCoordinates), h = maxInArray(stallsCoordinates) - l;
        Arrays.stream(stallsCoordinates).sorted();
        int l = 1, h = stallsCoordinates[stallsCoordinates.length-1] - stallsCoordinates[0];
        while(l <= h){
            int mid = (l + h) / 2;
            if (canWePlaceCows(stallsCoordinates,noOfCows,mid)){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return h;
    }

    static int canAllocate(int[] books, int limit){
        int students = 1, got = 0;
        for(int i = 0; i < books.length; i++){
            got += books[i];
            if(got > limit){
                students++;
                got = books[i];
            }
        }
        return students;
    }
    static int bookAllocation(int[] books, int noOfStudents){
        int l = maxInArray(books), h = sumOfElementsOfArray(books);
        if(noOfStudents > books.length) return -1;
        while(l <= h){
            int mid = (l + h) / 2;
            int students = canAllocate(books,mid);
            if(students > noOfStudents) l = mid + 1;
            else h = mid - 1;
        }
        return l;
    }

    static int paintersPartition(int[] walls, int workers){
        // this problem is same as Book Allocation so...
        return bookAllocation(walls,workers);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 3, 5, 6, 6, 7, 9, 9, 10};
        int[] rttdArr = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        int[] arr2 = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        int[] peaky = {1, 2, 3, 4, 5, 6, 7, 8, 5, 1};
        int[] piles = {3, 6, 7, 11};
        int[] bloomDays = {7, 7, 7, 7, 13, 11, 12, 7};
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr3 = {2, 3, 4, 7, 11};
        int[] stallsCoordinates = {0, 3, 4, 7, 10, 9};
        int[] books = {25, 46, 28, 49, 24};
        int[] walls = {10, 20, 30, 40};


//        System.out.println(paintersPartition(walls,2));
//        System.out.println(bookAllocation(books,3));
//        System.out.println(aggressiveCows(stallsCoordinates,4));
//        System.out.println(kthMissingPositiveNumber(arr3,5));
//        System.out.println(capacityToShipPackagesWithinDDays(weights,5));
//        System.out.println(days(weights,15));
//        System.out.println(smallestDivisorGivenAThreshold(new int[] {1,2,5,9},7));
//        System.out.println(bouquetsInMinimumDays(bloomDays,2,4));
//        System.out.println(kokoEatingBanana(piles,8));
//        System.out.println(nthRootOf(10000,4));
//        System.out.println(squareRootOf(10000));
//        System.out.println(peakElement(new int[] {1,5,1,2,1}));
//        System.out.println(singleElementInSortedArrayOptimised(arr2));
//        System.out.println(singleElementInSortedArray(arr2));
//        System.out.println(numberOfRotationInArray(rttdArr));
//        System.out.println(minimumInRotatedSortedArray(rttdArr));
//        System.out.println(searchInRotatedArray(rttdArr,9));
//        System.out.println(countOccurrenceOfANumber(arr, 11));
//        System.out.println(squareRootOf(15));
//        System.out.println(upperBound(arr, 6, 0, arr.length - 1, arr.length));
//        System.out.println(lowerBound(arr, 6, 0, arr.length - 1, arr.length));
//        System.out.println(findCeil(arr,8));
//        System.out.println(findFloor(arr,8));
//        System.out.println(Arrays.toString(occurrences(arr, 6)));
    }
}
