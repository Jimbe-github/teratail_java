package teratail_java.q_ay50nnzp02k8wa;
//package Test;

import java.util.*;

public class BingoTest {
  public static void main(String[] args) {
    BingoCounter bingoCounter = new BingoCounter();
    Sheet sheet = new Sheet(bingoCounter, new Random());
    Receiver receiver = new Receiver();
    for(int n; (n=receiver.receive())!=Receiver.END; ) {
      if(n != Receiver.ENTER) sheet.setHole(n);
      sheet.print();
      bingoCounter.print();
    }
    System.out.println("ビンゴを終了します。");
  }
}

class Cell {
  interface Listener {
    void onChange(Cell cell);
  }

  static Cell[] createArray(int start, int size) {
    Cell[] a = new Cell[size];
    for(int i=0; i<size; i++) a[i] = new Cell(start + i);
    return a;
  }

  private List<Listener> listenerList = new ArrayList<>();
  private int num;
  private boolean isHole;

  Cell(int num) {
    if(num == -1 || num > 0) {
      this.num = num;
      isHole = num == -1;
    } else {
      throw new IllegalArgumentException();
    }
  }

  int getNum() { return num; }
  String getText() { return String.format(num==-1?"＠":isHole?"〇":"%2d", num); }

  void setHole() {
    isHole = true;
    for(Listener l : listenerList) l.onChange(this);
  }
  boolean isHole() { return isHole; }

  void addListener(Listener l) { listenerList.add(l); }
}

class HolesCounter implements Cell.Listener {
  interface Listener {
    void onChange(HolesCounter counter);
  }

  private Listener listener;
  private Set<Cell> leftCells = new HashSet<>();

  HolesCounter(Listener listener) {
    this.listener = listener;
  }

  void append(Cell cell) {
    if(!cell.isHole()) {
      leftCells.add(cell);
      cell.addListener(this);
    }
  }
  @Override
  public void onChange(Cell cell) {
    if(cell.isHole() && leftCells.remove(cell)) {
      if(isReach() || isBingo()) listener.onChange(this);
    }
  }
  boolean isReach() { return leftCells.size() == 1; }
  boolean isBingo() { return leftCells.size() == 0; }
}

class BingoCounter implements HolesCounter.Listener {
  private int reach, bingo;

  @Override
  public void onChange(HolesCounter counter) {
    if(counter.isReach()) {
      reach ++;
    } else if(counter.isBingo()) {
      reach --;
      bingo ++;
    }
  }

  void print() {
    System.out.println("リーチ：" + reach);
    System.out.println("ビンゴ：" + bingo);
  }
}

class Arrays {
  static <T> T[] suffle(T[] a, Random rnd) {
    for(int i=a.length-1; i>=0; i--) swap(a, i, rnd.nextInt(a.length));
    return a;
  }
  static private <T> void swap(T[] a, int i, int j) {
    T t = a[i];
    a[i] = a[j];
    a[j] = t;
  }
}

class Sheet {
  private static final int SIZE = 5;
  private static final int CENTER = SIZE * SIZE / 2;

  private Cell[] numbers = new Cell[SIZE*SIZE];
  private HolesCounter[] counters = new HolesCounter[SIZE*2+2];

  Sheet(BingoCounter bingoCounter, Random rnd) {
    for(int i=0; i<counters.length; i++) counters[i] = new HolesCounter(bingoCounter);

    for(int i=0,k=0; i<SIZE; i++) {
      Cell[] cells = Arrays.suffle(Cell.createArray(i*15+1, 15), rnd); //15個
      for(int j=0; j<SIZE; j++,k++) {
        Cell cell = k == CENTER ? new Cell(-1) : cells[j];
        numbers[k] = cell;

        counters[j].append(cell); //列
        counters[SIZE+i].append(cell); //行
        if(i == j) counters[SIZE*2].append(cell); //斜め(右下がり)
        if(i+j == SIZE-1) counters[SIZE*2+1].append(cell); //斜め(右上がり)
      }
    }
  }

  void print() {
    System.out.println("+--------------------+");
    for(int i=0,k=0; i<SIZE; i++) {
      for(int j=0; j<SIZE; j++,k++) {
        System.out.printf("| "+numbers[k].getText());
      }
      System.out.println(" |");
      System.out.println("+--------------------+");
    }
  }

  void setHole(int number) {
    Cell cell = searchCell(number);
    if(cell == null) return;
    cell.setHole();
  }
  private Cell searchCell(int num) {
    for(int k=0; k<SIZE*SIZE; k++) {
      if(numbers[k].getNum() == num) return numbers[k];
    }
    return null;
  }
}

class Receiver {
  static final int END = -1;
  static final int ENTER = 0;

  private Scanner scanner;

  Receiver() {
    scanner = new Scanner(System.in);
  }
  /**
   * @return 1-75 または END,ENTER
   */
  int receive() {
    while(true) {
      System.out.print("数字を入力してください。[enter:ビンゴカードを表示][end:ビンゴゲームを終了] ->");
      String str = scanner.nextLine();
      if(str.equals("end")) return END;
      if(str.equals("")) return ENTER;
      try {
        int number = Integer.parseInt(str);
        if(1 <= number && number <= 75) return number;
      } catch(NumberFormatException e) {
        //ignore
      }
      System.out.println("入力は1～75の範囲で行ってください。");
    }
  }
}