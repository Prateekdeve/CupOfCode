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
}