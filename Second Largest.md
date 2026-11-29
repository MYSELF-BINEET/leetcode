## 01. Second Largest

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/second-largest3735/1)

### Problem Description

**Task:** Given an array of positive integers arr[], return the second largest element from the array. If the second largest element doesn't exist then return -1.Note: The second largest element should not be equal to the largest element.Examples:Input: arr[] = [12, 35, 1, 10, 34, 1]

#### Examples

##### Example 1

- **Output:**
```text
-1
```
- **Explanation:** The largest element of the array is 10 and the second largest element does not exist.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-11-30 00:29:18
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int getSecondLargest(int[] arr) {
        int max=arr[0];
        int secondMax=Integer.MIN_VALUE;
        
        for(int i=1;i<arr.length;i++){
            if(max<arr[i]){
                secondMax=max;
                max=arr[i];
            }else if(secondMax<arr[i] && arr[i]!=max){
                secondMax=arr[i];
            }
        }
        
        return secondMax==Integer.MIN_VALUE ? -1 : secondMax;
    }
}
```

*Generated on: 11/30/2026, 12:29:47 AM*