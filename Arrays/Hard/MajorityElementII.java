import java.util.*;

public class MajorityElementII {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size of array:");
    n = sc.nextInt();

    int arr[] = new int[n];
    System.out.println("Enter elements of array:");
    for(int i=0;i<n;i++){
      arr[i] = sc.nextInt();
    }

    BruteForce(arr ,n);
    
    BetterMap(arr ,n);

  }
  static void BruteForce(int arr[] ,int n){
    List<Integer> result = new ArrayList<>();
    int threshold = n/3;

    for(int candIndex = 0;candIndex <n;candIndex++){
      int candidate = arr[candIndex];
      int frequency =0;
      for(int scanIndex =0; scanIndex<n; scanIndex++){
        if(arr[scanIndex] == candidate){
          frequency++;
        }
      }

      if(frequency >candidate && !result.contains(candidate)){
        result.add(candidate);
      }


      if(result.size() == 2){
        break;
      }
    }

    // Printing the result list
    System.out.println("Majority Elements are ="+result);
  }

  
  static void BetterMap(int arr[] ,int n){
    TreeMap<Integer ,Integer> frequency = new TreeMap<>();
    List<Integer> answer = new ArrayList<>();
    int threshold = n/3;

    for(int value:arr){
      frequency.put(value ,frequency.getOrDefault(value ,0)+1);
    }
    for(Map.Entry<Integer ,Integer> entry :frequency.entrySet()){
      if(entry.getValue() > threshold){
        answer.add(entry.getKey());
      }
      if(answer.size() == 2){
        break;
      }
    }

    System.out.println("Final List="+answer);
  }
}
