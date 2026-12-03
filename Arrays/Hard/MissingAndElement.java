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

    // BruteMissingRepeating(arr ,n);

    BetterApproach(arr ,n);

    OptimalApproach(arr ,n);
    sc.close();
  }

  static void BruteMissingRepeating(int arr[] ,int n){
    int missing = -1;
    int repeating = -1;

    for (int candidate = 1; candidate <=n; candidate++) {
      int frequency = 0;
      for(int value :arr){
        if(value == candidate){
          frequency++;
        }
        
      }
      // Repeating element 
      if(frequency > 1){
        repeating = candidate;
      }

      // Missing Element
      else if(frequency == 0){
        missing = candidate;
      }
      
    }

    System.out.println("Missing Element "+missing+" and repeating element is "+ repeating);
  }

  // Frequency Array
  static void BetterApproach(int arr[] ,int n){
    int missing = -1;
    int repeating = -1;

    int freqArr[] = new int[n+1];
    for(int value :arr){
      freqArr[value]++;
    }

    for(int value = 1;value <=n ;value++){
      if(freqArr[value] >1 ){
        repeating = value;
      }else if(freqArr[value] == 0){
        missing = value;

      }

    }

    System.out.println("Missing ="+missing+" Repeating ="+repeating);
  }

  static void OptimalApproach(int arr[] ,int n){
    
    int xorAll = 0;
    for(int value: arr) xorAll ^= value;
    for(int value =1 ;value <= n; value++){
      xorAll ^= value;
    } 
    int rightmostSetBit = xorAll & -xorAll;
    int first =0;
    int second =0;

    // Partition the input according to the differing bit
    for(int value:arr){
      // Place value in group selected by different bi
      if((value & rightmostSetBit) != 0){
        first ^= value;
      }else{
        second ^= value;
      }
    }

    // Partition the expected range in the same way.
    for(int value =1;value <= n;value++){
      if((value & rightmostSetBit) !=0){
        first ^= value;
      }else{
        second ^= value;
      }
    }
    // Determine which survivor appears twice actually
    int firstCount =0;
    for(int value :arr){
      // Count how often the first result appears in the input.
      if(value == first){
        firstCount++;
      }
    }

    // Return the result that appears twice as the duplicate
    if(firstCount == 2){
      System.out.println("Repeating Number:"+first);
      System.out.println("Missing Number:"+second);
    }else{
      System.out.println("Repeating Number:"+second);
      System.out.println("Missing Number:"+first);
    }
  }
}