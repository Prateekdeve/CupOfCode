import java.util.*;
public class CountInversions{
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.print"Enter array size:");
    n = sc.nextInt();

    int arr[] = new int[n];

    System.out.println("Enter array elements:");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    BruteForce(arr ,n);

    sc.close();
  }
}