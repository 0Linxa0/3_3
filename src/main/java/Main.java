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
    System.out.println();
    for (int q = 1; q <= i; q++) {
      for (int e = i; e > q; e--) {
        System.out.print(" ");
      }
      for (int u = 1; u <= q; u++) {
        System.out.print("*");
      }
      System.out.println();
    }

    System.out.println();
    for (int z = 1; z <= i; z++) {
      for (int o = i; o > z; o--) {
        System.out.print(" ");
      }
      for (int g = 1; g <= z; g++) {
        if (g == 1 || g == z || z == i) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }
}