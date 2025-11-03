import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    System.out.println("Podaj rozmiar");
    Scanner sk = new Scanner(System.in);
    int i = sk.nextInt();
    for (int t = 1; t <= i + 1; t++) {
      for (int y = 1; y <= t - 1; y++) {
        System.out.print("*");
      }
      System.out.println();
    }
    System.out.println();

    for (int x = 1; x <= i + 1; x++) {
      {
        for (int w = 1; w <= x - 1; w++) {
          if (w == 1 || w == x - 1) {
            System.out.print("*");

          } else if (x == i + 1) {
            System.out.print("*");
          } else {
            System.out.print(" ");

          }

        }
        System.out.println();

      }
    }
  }
}