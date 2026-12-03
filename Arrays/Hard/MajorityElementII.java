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

   // BruteForce(arr ,n);
    
   // BetterMap(arr ,n);

    OptimalApproach(arr ,n);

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

      if(frequency >threshold && !result.contains(candidate)){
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

  static void OptimalApproach(int arr[],int n){
    int candidate1 = arr[0];
    int candidate2 = arr[0];
    int count1 = 0;
    int count2 =0;
    int threshold = n/3;
    // Select at most two possible candidates
    for(int value: arr){
      // A match strengthens the first candidiate
      if(value == candidate1){
        count1++;
      }
      // A match for second candidate
      else if(value== candidate2){
        count2++;
      }
      // An empty first slot accepting the current candidate value
      else if(count1 == 0){
        candidate1= value;
        count1 =1;
      }
      // An empty second slot accepts current value as condidate
      else if(count2 == 0){
        candidate2 = value;
        count2 =1;
      }
      else{
        count1--;
        count2--;
      }
    }
    int verified1 =0;
    int verified2 =0;

    // Count the real frequencies of the selected candidate
    for(int value:arr){
      if(value == candidate1){
        verified1++;
      }
      if(value == candidate2){
        verified2++;
      }
    }
    List<Integer> answer = new ArrayList<>();
    if(verified1 >threshold){
      answer.add(candidate1);
    }if(candidate2 != candidate1 && verified2 > threshold){
      answer.add(candidate2);
    }

    System.out.println("Majority Element list ="+answer);
  }
}
