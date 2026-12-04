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

    OptimalMergeSortApproach(arr , n);
    sc.close();
  }

  // MergeSort Code
  static private int mergeSort(int[] arr ,int left ,int right){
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

  
  static void OptimalMergeSortApproach(int arr[] ,int n){
    int
  }
}