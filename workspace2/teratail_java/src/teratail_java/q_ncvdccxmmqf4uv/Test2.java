//package testpack2_myInherit;
package teratail_java.q_ncvdccxmmqf4uv;

import java.util.ArrayList;
import java.util.List;

public class Test2 {
  public static void main(String[] args) {
    User2 villager1 = new User2(Job.Wizard, -1);
    User2 villager2 = new User2(Job.Priest, 2000);
    User2 villager3 = new User2(Job.Warrior, 3000);

    List<User2> party = new ArrayList<>();
    party.add(villager1);
    party.add(villager2);
    party.add(villager3);

    for(User2 tarCharacter : party) {
      tarCharacter.attackJudge();
      tarCharacter.output();
    }
    System.out.println("戦いに勝利した！");
  }
}