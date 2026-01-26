package sortingalgorithms;
import java.util.ArrayList;
import java.util.Collections;

public class BucketSort {
    static void bucketSort(float[] arr) {
        int n = arr.length;

        // Buckets;
        ArrayList<Float>[] buckets = new ArrayList[n];

        // Create empty buckets;
        for(int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<>();
        }
        
        // Add elements to our buckets;
        for(int i = 0; i < n; i++) {
            int bucketIndex = (int) arr[i] * n;
            buckets[bucketIndex].add((float) arr[i]);
        }

        // Sort each bucket individually;
        for(int i = 0; i < buckets.length; i++) {
            Collections.sort(buckets[i]);
        }

        // Merge all buckets to get final sorted array;
        int index = 0;
        for(int i = 0; i < buckets.length; i++) {
            ArrayList<Float> currBucket = buckets[i];
            for(int j = 0; j < currBucket.size(); j++) {
                arr[index++] = currBucket.get(j);
            }
        }
    }

    public static void main(String[] args) {
        float[] arr = {3.4f,4.5f,6.7f,2.9f,3.6f};

        bucketSort(arr);
    }
}
