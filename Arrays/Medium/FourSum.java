
import java.util.*;
public class FourSum{
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter array size:");
    n = sc.nextInt();

    System.out.println("Enter array elments:");
    int arr[]  = new int[n];
    for(int i=0;i<n;i++){
      arr[i] = sc.nextInt();
    }
    int target;
    // arr[i]+arr[j]+arr[k]+arr[l] == target
    System.out.print("Enter target value:");
    target = sc.nextInt();
    BruteForce(arr ,n,target);

    // Better Set Approach
    BetterSet(arr ,n ,target);
    sc.close();
  }

  // TC => O(n^4)
  static void BruteForce(int arr[],int n,int target){
    boolean found = false;
    for(int i=0;i<n-3;i++){
      for(int j=i+1; j<n-2;j++){
        for(int k=j+1;k<n-1;k++){
          for(int l=k+1;l<n;l++){
            int sum = arr[i]+arr[j]+arr[k]+arr[l];
            if(sum == target){
              found =true;
              System.out.print("["+arr[i]+","+arr[j]+","+arr[k]+","+arr[l]+"]");
            }
          }
        }
      }
    }

    if(!found ){
      System.out.println("No quadruplet found.");
    }
  }

  // Better Approach -> O(n^3)* log(n)
  static void BetterSet(int arr[] ,int n ,int target){
    Set<List<Integer>> ans = new HashSet<>();

    for(int i=0;i<n;i++){
      for(int j=0;j<n;j++){
        HashSet<Integer> hashSet = new HashSet<>();

        for(int k = j+1 ;k<n ;k++){
          int sum = arr[i] + arr[j]+ arr[k];

          int fourth = target-sum;
          if(hashSet.contains(fourth)){
            List<Integer> temp = new ArrayList<>();
            temp.add(arr[i]);
            temp.add(arr[j]);
            temp.add(arr[k]);
            temp.add(fourth);
            Collections.sort(temp);

            ans.add(temp);
          }
          hashSet.add(arr[k]);
        }
      }
    }

    //Quadruplet check 
    if (ans.isEmpty()){
      System.out.println("No quadruplet found.");
    }
    for(List<Integer> quad :ans){
      System.out.println(quad);
    }
  }
}