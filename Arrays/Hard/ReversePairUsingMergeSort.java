import java.util.*;
public class ReversePairUsingMergeSort{
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size:");
    n = sc.nextInt();
    int nums[] = new int[n];
    System.out.println("Enter array elements:");
    for (int i = 0; i < n; i++) {
      nums[i] = sc.nextInt();
    }

    //BruteForce(nums ,n);

    int pairs =OptimalMSort(nums,n);
    System.out.println("Pairs ="+pairs);
    sc.close();
  }

  static void BruteForce(int nums[] ,int n){
    int pairs =0;

    for(int left =0;left <n; left++){
      long leftValue = nums[left];

      //Check only positions that appear after the left index.
      for(int right = left+1 ;right <n;right++){
        long doubleRight = 2L *nums[right];

        // Reverse pair needs the left value to be more than twice right value
        if(leftValue >doubleRight){
          pairs++;
        }
      }
    }
    System.out.println("Value of pairs is "+pairs);
  }

  static int OptimalMSort(int nums[] ,int n){
    int[] arr = Arrays.copyOf(nums ,nums.length);

    // Arrays with fewer than two values cannot form a pair
    if(n <2){
      return 0;
    } 
    return mergeSort(arr ,0 ,n-1);
  }

  // MergeSort Code
  private static int mergeSort(int[] arr ,int left ,int right){
    if(left >= right){
      return 0;
    }
    int mid = left+(right -left)/2;
    int pairs =0;
    
    pairs += mergeSort(arr, left, mid);
    pairs += mergeSort(arr, mid+1, right);
    pairs += countCrossPairs(arr ,left ,mid ,right);
    mergeSortedHalves(arr ,left,mid,right);

    return pairs;
  }
  // Return cross pairs
  private static int countCrossPairs(int[] arr ,int left ,int mid ,int right){
    int pairs =0;
    int rightPointer = mid+1;
    
    //Count how many right-half values are valid 
    for(int leftPointer = left;leftPointer <= mid; leftPointer++){
      long leftValue = arr[leftPointer];
      // Move accross right-half values that satisfy the reverse-pair condition
      while(rightPointer <= right && leftValue > 2L * arr[rightPointer]){
        rightPointer++;
      }
      pairs += rightPointer -(mid+1);
    }
    return pairs;
  }

  // Merge two sorted halves into one sorted range
  private  static void mergeSortedHalves(int[] arr ,int left ,int mid ,int right){
    int[] merged = new int[right -left+1];
    int first = left;
    int second = mid+1;
    int write = 0;
    
    // Merge the smaller available value from the two halves
    while(first<= mid && second <= right){
      if(arr[first] <= arr[second]){
        merged[write] = arr[first];
        first++;

      }else{
        merged[write] = arr[second];
        second++;
      }
      write++;
    }

    // Copy remaining value to left half
    while(first <= mid){
      merged[write] = arr[first];
      first++;
      write++;
    }
    // Copy any remaining values from the left half
    while(second <= right){
      merged[write] = arr[second];
      second++;
      write++;
    }
    for(int index =0;index <merged.length;index++){
      arr[left+index] = merged[index];
    }
  }
}