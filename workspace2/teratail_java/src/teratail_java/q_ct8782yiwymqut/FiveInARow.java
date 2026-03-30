package teratail_java.q_ct8782yiwymqut;

import java.util.Scanner;

public class FiveInARow {
  public static String table[][] = new String[5][5];

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("五目並べの盤面を'O''X'もしくは'.'で入力してください。");
    for(int row=0; row<5; ) {
      System.out.print((row+1)+"行目: ");
      String line = scan.nextLine();
      if(!line.matches("[OX.]{5}")) {
        System.out.println("※ 'O''X'もしくは'.'で5文字を入力してください。");
        continue;
      }
      table[row++] = line.split("");
    }

    System.out.println("確認");
    for(int i=0;i<5; i++) {
      for(int j=0; j<5; j++) {
        System.out.print(table[i][j]);
      }
      System.out.println();
    }
  }
}
