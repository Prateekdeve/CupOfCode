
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

    // Optimal Approach 
    Optimal(arr ,n ,target);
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

  // Optimal Approach  => O(n^3)
  static void Optimal(int arr[] ,int n ,int target){
    List<List<Integer>> answer = new ArrayList<>();

    Arrays.sort(arr);

    for(int first =0;first <n-3;first++){
      if(first >0 && arr[first] == arr[first-1]){
        continue;
      }
      for(int second = first+1 ;second < n-2 ;second++){
        if(second > first +1 && arr[second] == arr[second-1])
          continue;
        
        int left =second +1;
        int right = n-1;
        while(left <right){
          long sum = (long) arr[first] + arr[second]+ arr[left] + arr[right];
          if(sum <target){
            left++;
          }else if(sum >target){
            right--;
          }else{
            answer.add(Arrays.asList(arr[first],arr[second] ,arr[left] ,arr[right]));
            left++;
            right--;
            
            while(left <right && arr[left] == arr[left-1]){
              left++;
            }
            while(left <right && arr[right] == arr[right+1]){
              right--;
            }
          }
        }
      }
    }
    System.out.println("Final List is ");
    if(answer.isEmpty()){
      System.out.println("No quadruplets found");
    }else{
      for(List<Integer> quad: answer){
        System.out.println(quad);
      }
    }
  }
}