package teratail_java.q_ggwst5khkh3wbe;

import java.util.*;

public class Main {
  public static void main(String[] args) {
    System.out.println(collisions(input()) ? "Yes" : "No");
  }

  static Person[] input() {
    try(Scanner sc = new Scanner(System.in);) {
      int n = sc.nextInt();
      Person.Factory factory = new Person.Factory(n);
      for(int i=0; i<n; i++){
        int x = sc.nextInt();
        int y = sc.nextInt();
        factory.add(i, x, y);
      }
      String s = sc.next();
      for(int i=0; i<s.length(); i++) {
        factory.setDir(i, s.substring(i,i+1));
      }
      return factory.getAll();
    }
  }

  static boolean collisions(Person[] persons) {
    Map<Integer,MinMax> map = new HashMap<>();
    for(Person p : persons) {
      MinMax minmax = map.get(p.y);
      //System.out.println("minmax="+minmax);
      if(minmax == null) map.put(p.y, new MinMax(p));
      else if(minmax.put(p).isCollision()) return true;
    }
    return false;
  }
}

class Person {
  static class Factory {
    private Person[] persons;
    Factory(int size) {
      persons = new Person[size];
    }
    void add(int i, int x, int y) { persons[i] = new Person(x, y, Dir.N); }
    void setDir(int i, String dir) { persons[i] = new Person(persons[i], Person.Dir.valueOf(dir)); }
    Person[] getAll() { return Arrays.copyOf(persons, persons.length); } //防御コピー
  }

  enum Dir { N, L, R };

  final int x, y;
  final Dir dir;
  private Person(int x, int y, Dir dir) {
    this.x = x;
    this.y = y;
    this.dir = dir;
  }
  private Person(Person p, Dir dir) {
    this(p.x, p.y, dir);
  }
  @Override
  public String toString() {
    return "[x="+x+", y="+y+", dir="+dir+"]";
  }
}

class MinMax {
  private Person min, max;
  private boolean collision;
  MinMax(Person p) {
    put(p);
  }
  MinMax put(Person p) {
    if(p.dir == Person.Dir.R && (min == null || min.x > p.x)) min = p; //右向きの一番左
    if(p.dir == Person.Dir.L && (max == null || max.x < p.x)) max = p; //左向きの一番右
    collision = min != null && max != null && min.x < max.x;
    //System.out.println(""+this);
    return this;
  }
  boolean isCollision() { return collision; }
  @Override
  public String toString() {
    return "[min="+min+", max="+max+", collision="+collision+"]";
  }
}