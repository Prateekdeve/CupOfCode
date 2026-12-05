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

    OptimalMSort(nums,n);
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
  private int mergeSort(int[] arr ,int left ,int right){
    if(left >= right){r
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
  

}