package searchingalgorithms;

public class BinarySearch {

    static int search(int[] arr, int target, int l, int h){
        if(l > h) return -1;
        int mid = (l + h) / 2;
        if(arr[mid] == target){
            return mid;
        } else if(arr[mid] < target){
            return search(arr,target,mid+1,h);
        } else if(arr[mid] > target){
            return search(arr,target,l,mid-1);
        } else {
            return -1;
        }
    }

    static int binarySearch(int[] arr, int target){

        return search(arr,target,0,arr.length-1);
    }

    static int binarySearchIterative(int[] arr, int target){
        int l = 0, h = arr.length-1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] < target){
                l = mid+1;
            }
            else if(arr[mid] > target){
                h = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {-3,-2,-1,0,9,4,6,0};
        System.out.println(binarySearch(arr,4));
        System.out.println(binarySearchIterative(arr,4));
        
    }
}
