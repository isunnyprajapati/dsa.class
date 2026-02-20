Quick Sort's in-place partitioning makes it more memory-efficient than Merge Sort in practice, 
but the worst-case space complexity can be higher when the partitioning is unbalanced.

Time Complexity:
Best Case: O(n log n) when the pivot choices consistently lead to balanced partitions.
Average Case: O(n log n)
Worst Case: O(n^2) when the pivot choices consistently lead to unbalanced partitions. 
However, with good pivot selection strategies (e.g., using the median element), 
this can be mitigated.

Space Complexity:
O(log n) auxiliary space for the recursive call stack in the best and average cases.
O(n) in the worst case when the partitioning is highly unbalanced.
Quick Sort's in-place partitioning makes it more memory-efficient than Merge Sort in practice, 
but the worst-case space complexity can be higher when the partitioning is unbalanced.

Quick Sort tends to perform well in practice and is often faster than other O(n log n) algorithms, 
but its worst-case time complexity is worse than Merge Sort.

Merge Sort's space complexity makes it less memory-efficient compared to some other sorting algorithms, 
but its stable performance and guaranteed O(n log n) time complexity in all cases make it a preferred 
choice for certain scenarios.

Space Complexity:
O(n) additional space is required for the temporary arrays during the merging process.
It has a space complexity of O(n) due to the need for additional space for merging.