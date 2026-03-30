package teratail_java.q_9hvb8g6b8hkrnd;

import java.util.Random;

public class Main {
  public static void main(String[] args) {
    int a1 = execute(new Api1());
    String a2 = execute(new Api2(100, "ABC"));
    int a3 = execute(() -> {
      System.out.println("api3 の処理");
      return 456;
    });
    System.out.println("a1="+a1+", a2="+a2+", a3="+a3);

    Random r = new Random(System.currentTimeMillis());
    execute(() -> {
      if(r.nextBoolean()) {
        System.out.println("ERROR");
        throw new Func.Exception();
      }
      System.out.println("OK");
      return 0;
    });
  }

  static <T> T execute(Func<T> func) {
    while(true) {
      try {
        return func.exec();
      } catch(Func.Exception e) {
        System.out.println("enter");
      }
    }
  }
}

@FunctionalInterface
interface Func<T> {
  static class Exception extends Throwable {}
  T exec() throws Func.Exception;
}

class Api1 implements Func<Integer> {
  public Integer exec() throws Func.Exception {
    System.out.println("api1 の処理");
    return -123;
  }
}
class Api2 implements Func<String> {
  final int arg1;
  final String arg2;
  Api2(int arg1, String arg2) {
    this.arg1 = arg1;
    this.arg2 = arg2;
  }
  public String exec() throws Func.Exception {
    System.out.println("api2 の処理 (arg1="+arg1+",arg2='"+arg2+"')");
    return "XYZ";
  }
}