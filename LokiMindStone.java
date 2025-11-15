import java.util.Arrays;
import java.util.Scanner;

public class LokiMindStone {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int arr[] = new int[n];
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
      sum = sum + arr[i];
    }
    Arrays.sort(arr);
    int sum1 = 0, count = 0;
    for (int i = arr.length - 1; i >= 0; i--) {
      sum1 = sum1 + arr[i];
      sum = sum - arr[i];
      count++;
      if (sum1 > sum) {
        break;
      }

    }
    System.out.println(count);
  }
}
