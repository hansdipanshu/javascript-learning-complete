import java.util.Scanner;

public class IronMagnet {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String str = sc.next();
    int res = 0, j = 0;
    for (int i = 0; i < str.length(); i++) {
      if (str.charAt(i) == 'N') {
        j++;
      } else {
        j--;
        if (j < 0) {
          j++;
          res++;
        }
      }
    }
    res = res + j;
    System.out.println(res);
  }
}
