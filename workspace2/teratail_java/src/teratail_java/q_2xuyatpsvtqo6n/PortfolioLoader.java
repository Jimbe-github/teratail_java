package teratail_java.q_2xuyatpsvtqo6n;

import java.io.*;
import java.util.*;

public class PortfolioLoader {
  public static void main(String[] args) {
    PortfolioLoader portfolioLoader = new PortfolioLoader();
    Portfolio portfolio = portfolioLoader.load("ExPortfolio.txt");
    System.out.println(portfolio);
  }

  enum IssueFactory {
    BondFactory("Bond") {
      public Issue create(String[] split) {
        int maturity = Integer.parseInt(split[5]);
        double coupon = Double.parseDouble(split[4]);
        return new Bond(split[1], split[2], maturity, coupon);
      }
    },
    StockFactory("Stock") {
      public Issue create(String[] split) {
        Stock.Market market = Stock.Market.valueOf(split[3]);
        return new Stock(split[1], split[2], market);
      }
    };

    static IssueFactory getInstance(String name) {
      for(IssueFactory f : values()) if(f.name.equals(name)) return f;
      return null;
    }
    static String names() {
      StringJoiner sj = new StringJoiner(",");
      for(IssueFactory f : values()) sj.add(f.name);
      return sj.toString();
    }
    private String name;
    IssueFactory(String name) {
      this.name = name;
    }
    abstract Issue create(String[] split);
  }

  public Portfolio load(String filename) {
    Portfolio portfolio = new Portfolio();
    try(BufferedReader br = new BufferedReader(new FileReader(filename))) {
      for(String line; (line = br.readLine()) != null; ) {
        String[] split = line.split(",");
        IssueFactory factory = IssueFactory.getInstance(split[0]);
        if(factory == null) {
          System.out.println("1列目が"+IssueFactory.names()+"のどれでもありません。");
          continue;
        }
        portfolio.addPosition(new Position(factory.create(split), Double.parseDouble(split[6])));
      }
    } catch(IOException e) {
      System.out.println("エラー：ファイル名を確認してください");
      e.printStackTrace();
    }
    return portfolio;
  }
}

class Portfolio implements Iterable<Position> {
  private Position[] positions = new Position[0];
  private int length = 0;
  public void addPosition(Position p) {
    Position exists = findPosition(p.getIssue());
    if(exists == null) {
      if(length >= positions.length) expandArray();
      positions[length++] = p;
    } else {
      exists.addAmount(p.getAmount());
    }
  }
  private void expandArray() {
    Position[] newArray = new Position[positions.length + 5];
    System.arraycopy(positions, 0, newArray, 0, length);
    positions = newArray;
  }
  private Position findPosition(Issue issue) {
    for(Position p : this) if(p.getIssue().equals(issue)) return p;
    return null;
  }
  public int getLength() { return length; }
  public Position getPosition(int index) {
    if(index < 0 || length <= index) throw new ArrayIndexOutOfBoundsException(index);
    return positions[index];
  }
  @Override
  public Iterator<Position> iterator() {
    return new Iterator<Position>() {
      private int index = 0;
      @Override
      public Position next() {
        return positions[index++];
      }
      @Override
      public boolean hasNext() {
        return index < length;
      }
    };
  }
}

//q373056

class Issue {
  protected String code;
  protected String name;
  Issue(String code, String name) {
    if(code == null || name == null) throw new NullPointerException();
    this.code = code;
    this.name = name;
  }
  String getCode() { return code; }
  String getName() { return name; }

  @Override
  public int hashCode() {
    return Objects.hash(code, name);
  }
  @Override
  public boolean equals(Object obj) {
    if(this == obj) return true;
    if(obj == null) return false;
    if(getClass() != obj.getClass()) return false;
    Issue other = (Issue) obj;
    return code.equals(other.code) && name.equals(other.name);
  }
}

class Stock extends Issue {
  public enum Market {
    TSE, OSE, NSE;
  }
  private Market market;
  Stock(String code, String name, Market market) {
    super(code, name);
    if(market == null) throw new NullPointerException();
    this.market = market;
  }
  @Override
  public String toString() {
    return new StringJoiner(",","Stock [","]")
        .add("code="+code)
        .add("name="+name)
        .add("Market="+market)
        .toString();
  }
}

class Bond extends Issue {
  private int maturity;
  private double coupon;

  Bond(String code, String name, int maturity, double coupon) {
    super(code, name);
    this.maturity = maturity;
    this.coupon = coupon;
  }
  @Override
  public String toString() {
    return new StringJoiner(",","Bond [","]")
        .add("code="+code)
        .add("name="+name)
        .add("maturity="+maturity)
        .add("coupon="+coupon)
        .toString();
  }
}

class Position {
  private Issue issue;
  private double amount;

  Position() {}
  Position(Issue issue, double amount) {
    setIssue(issue);
    setAmount(amount);
  }

  void setIssue(Issue issue) { this.issue = issue; }
  Issue getIssue() { return issue; }

  void setAmount(double amount) { this.amount = amount; }
  void addAmount(double amount) { this.amount += amount; }
  double getAmount() { return amount; }

  @Override
  public String toString() {
    return new StringJoiner(",","Position [","]")
        .add("issue="+issue)
        .add("amount="+amount)
        .toString();
  }
}