import java.util.*;
public class MissingAndElement{
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size:");
    n = sc.nextInt();
    int arr[] = new int[n];
    System.out.print("Enter array elements:");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    BruteMissingRepeating(arr ,n);
    sc.close();
  }

  static void BruteMissingRepeating(int arr[] ,int n){
    
  }
}