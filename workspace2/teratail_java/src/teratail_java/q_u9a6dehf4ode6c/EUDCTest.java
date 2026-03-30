package teratail_java.q_u9a6dehf4ode6c;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class EUDCTest extends JFrame {
  public static void main(String[] args) {
    new EUDCTest().setVisible(true);
  }
  public EUDCTest() {
    super("EUDCテスト(\ue000)");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(300,100);

    JLabel label = new JLabel("あいう\ue000えお");

    add(label);
  }
}
