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

    BruteForce(nums ,n);
    sc.close();
  }

  static void BruteForce(int nums[] ,int n){

  }
}