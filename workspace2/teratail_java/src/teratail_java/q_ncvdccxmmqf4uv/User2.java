//package testpack2_myInherit;
package teratail_java.q_ncvdccxmmqf4uv;

import java.util.Random;

enum Job {
  Wizard("魔法使い", 1),
  Priest("僧侶", 2),
  Warrior("戦士", 10);

  final String name;
  final int magnification;
  Job(String name, int magnification) {
    this.name = name;
    this.magnification = magnification;
  }

  @Override
  public String toString() { return name; }
}

enum Personality {
  GreatMaster("豪傑", 20, "全力で攻撃 !!"),
  HardWorker("頑張り屋", 10, "通常攻撃 !"),
  FrailPerson("虚弱者", 5, "力が入らない！");

  final String text;
  final int damage;
  final String motion;
  Personality(String text, int damage, String motion) {
    this.text = text;
    this.damage = damage;
    this.motion = motion;
  }

  private static Random rnd = new Random(); // Randomクラスの生成
  static Personality getRandomValue() {
    int type = rnd.nextInt(7); // 0～6の範囲で乱数を取得
    if(type >= 3) {
      return Personality.GreatMaster;
    } else if(type >= 1) {
      return Personality.HardWorker;
    }
    return Personality.FrailPerson;
  }
}

class User2 extends Character {
  private Personality personality;

  User2(Job job, int amount) {
    super(job);
    this.personality = Personality.getRandomValue();
  }

  void attackJudge() {
    System.out.println(personality.motion);
  }

  void output() {
    if(job == Job.Wizard) {
      magicAttack();
    }
  }
}