A. Project Overview

In this project, three algorithms were implemented and analyzed:

Selection Sort (basic sorting)
Merge Sort (advanced sorting)
Binary Search (searching)

The main goal was to compare their performance using execution time and analyze how they behave with different input sizes and data types.

B. Algorithm Descriptions
Selection Sort

Selection Sort repeatedly finds the minimum element and places it at the correct position.

Time Complexity:
O(n²) for all cases

Merge Sort

Merge Sort uses a divide-and-conquer approach by splitting the array and merging sorted parts.

Time Complexity:
O(n log n) for all cases

Binary Search

Binary Search finds an element by repeatedly dividing the array in half.

Time Complexity:
O(log n)

C. Experimental Results

Experiments were conducted on:

Small arrays (10 elements)
Medium arrays (100 elements)
Large arrays (1000 elements)

Both random and sorted arrays were tested.

 D. Analysis Questions
1. Which sorting algorithm performed faster? Why?

Merge Sort performed faster than Selection Sort, especially for medium and large arrays.
This is because Merge Sort has a lower time complexity O(nlogn), while Selection Sort always runs in O(n
2
), which becomes very slow as the input size increases.

2. How does performance change with input size?

As the input size increases:

Selection Sort becomes significantly slower because its time grows quadratically
Merge Sort increases much more slowly due to logarithmic factor

So, the difference in performance becomes more noticeable with larger arrays.

3. How does sorted vs unsorted data affect performance?
   Selection Sort shows almost no difference between sorted and unsorted data because it always checks all elements
   Merge Sort also behaves similarly regardless of input order
   However, Binary Search only works on sorted arrays

So, sorted data is required for searching, but not very important for these sorting algorithms.

4. Do the results match the expected Big-O complexity?

Yes, the results match theoretical expectations:

Selection Sort was slow → consistent with O(n²)
Merge Sort was fast → consistent with O(n log n)
Binary Search was very fast → consistent with O(log n)

This confirms that Big-O notation reflects real performance.

5. Which searching algorithm is more efficient? Why?

Binary Search is more efficient than Linear Search because it reduces the search space by half at each step.

This results in O(log n) time complexity, compared to O(n) for Linear Search.

6. Why does Binary Search require a sorted array?

Binary Search works by comparing the middle element and eliminating half of the array.

This is only possible if the array is sorted.
If the array is not sorted, we cannot determine which half to ignore.
![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)

## Results for Different Array Sizes

| Array Size | Selection Sort (ns) | Merge Sort (ns) | Binary Search (ns) |
|------------|--|-------|----------|
| 10         | 7600 | 13900    1900        
| 100        | 245100    171300   4800
| 1000       | 25477100  178300   2300
