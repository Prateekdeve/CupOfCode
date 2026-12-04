import java.util.*;
public class CountInversions{
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter array size:");
    n = sc.nextInt();

    int arr[] = new int[n];

    System.out.println("Enter array elements:");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    BruteForce(arr ,n);

    int result = OptimalMergeSortApproach(arr , n);
    System.out.println("Result is"+result);
    
    sc.close();
  }
  // Merge and Count Code
  private static int mergeAndCount(int[] arr ,int left ,int mid ,int right){
    int[] merged = new int[right-left+1];
    int first = left;
    int second = mid+1;
    int index = 0;
    int inversions = 0;

    // Combine both sorted halves and count cross inversions.
    while(first <= mid && second <= right){
      // Choodse the left value when it is not greater ; otherwise the right one
      if(arr[first] <= arr[second]){
        merged[index] = arr[first];
        first++;
      }else{
        inversions += mid- first +1;
        merged[index] = arr[second];
        second++;
      }
      index++;
    }
    // Copy any values still remaining in the left half
    while(first <= mid){
      merged[index] = arr[first];
      first++;
      index++;
    }
    // Copy any values still remaining in the right half
    while(second <= right){
      merged[index]= arr[second];
      second++;
      index++;
    }
    // Move the sorted values back into the active range
    for(int current =0;current<merged.length;current++){
      arr[left+current] = merged[current];
    }
    return inversions;
  }
  // MergeSort Code
  private static int mergeSort(int[] arr ,int left ,int right){
    // Range with 0 or value has no invesions
    if(left >= right){
      return 0;
    }
    int mid = left+ (right -left)/2;
    int inversions =0;

    inversions += mergeSort(arr,left,mid);
    // Count inversions for right half
    inversions += mergeSort(arr ,mid+1 ,right);

    // Count inversions formed inside the right half
    inversions += mergeAndCount(arr ,left ,mid ,right);

    return inversions;
  }

  
  static void BruteForce(int arr[] ,int n){
    int inversions = 0;
    for(int left =0;left <n ;left++){
      for(int right = left+1; right <n; right++){
        if(arr[left] > arr[right]){
          inversions++;
        }
      }
    }
    System.out.print("No of inversions ="+inversions);
  }

  // Optimal Approach -> Merge Sort
  static int OptimalMergeSortApproach(int arr[] ,int n){
    if(arr.length <= 1){
      return 0;
    }
    return mergeSort(arr ,0 ,arr.length-1);
  }
}