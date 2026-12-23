## 01. Aggressive Cows

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/aggressive-cows/1)

### Problem Description

**Task:** Given an integer array arr[], which denotes the positions of stalls. All the positions are distinct. There are k aggressive cows.Assign the cows to the stalls such that the minimum distance between any two cows is maximized.Examples:Input: arr[] = [1, 2, 4, 8, 9], k = 3

#### Examples

##### Example 1

- **Output:**
```text
4
```
- **Explanation:** The first cow can be placed at arr[0], the second at arr[1], and the third at arr[4]. In this arrangement, the minimum distance between any two cows is 4 (between arr[1] and arr[4]), which is the maximum possible among all valid arrangements.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n log m)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-23 08:31:20
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int aggressiveCows(int[] arr, int k) {
        Arrays.sort(arr);
        
        int low=0;
        int high=arr[arr.length-1]-arr[0];
        int res=0;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            
            if(isPossible(arr,k,mid)){
                res=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        
        return res;
    }
    
    private boolean isPossible(int[] arr,int k,int mid){
        int cnt=1;
        int prev=arr[0];
        
        for(int i=1;i<arr.length;i++){
            if(arr[i]-prev>=mid){
                prev=arr[i];
                cnt++;
            }
        }
        
        return cnt>=k;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2024-05-06 18:43:47
- **Status:** Correct
- **Marks:** 8

```java
// User function Template for Java
class Solution {
    public static boolean isvalid(int[] st,int n,int k,int mid){
        int cow=1;
        int last=st[0];
        for(int i=1; i<n; i++){
            if(st[i]-last>=mid){
                cow++;
                last=st[i];
            }
        }
        
        if(cow>=k){
            return true;
        }
        
        return false;
        
    }
    public static int solve(int n, int k, int[] stalls) {
        Arrays.sort(stalls);
        int low=1;
        int high=stalls[n-1];
        
        while(low<=high){
            int mid=(low+high)/2;
            
            if(isvalid(stalls,n,k,mid)==true){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}
```

*Generated on: 12/23/2026, 8:32:50 AM*