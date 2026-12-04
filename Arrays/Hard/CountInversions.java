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

    sc.close();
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
}