package teratail_java.q_e9k3btb5fhe5po;

import java.awt.*;
import java.util.Arrays;

import javax.swing.*;

public class CardLayoutTest extends JFrame {
  public static void main(String[] args) {
    new CardLayoutTest().setVisible(true);//ウィンドウを可視状態にする
  }

  CardLayoutTest() {
    super("CardLayoutTest");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//ウィンドウの閉じるボタンをおすとアプリが終了する
    setSize(600, 400);
    setLocationRelativeTo(null);

    MainPanel mainPanel = new MainPanel(new Color[]{Color.CYAN,Color.MAGENTA,Color.YELLOW,Color.PINK,Color.GREEN});
    add(mainPanel, BorderLayout.CENTER);
    add(mainPanel.createSelectPanel(), BorderLayout.SOUTH);
  }
}

class MainPanel extends JPanel {
  private static final int BORDER_WIDTH = 10;

  private Color[] panelColors;
  private CardLayout cardLayout;

  MainPanel(Color[] panelColors) {
    super(null);
    cardLayout = new CardLayout();
    setLayout(cardLayout);

    if(panelColors == null || panelColors.length < 1) throw new IllegalArgumentException("panelColors");
    this.panelColors = Arrays.copyOf(panelColors, panelColors.length); //防御コピー

    for(int i=0; i<panelColors.length; i++) {
      add(createContentsPanel(i, panelColors[i]), getName(i));
    }
  }

  private String getName(int i) { return ""+i; }

  private JPanel createContentsPanel(int num, Color bg) {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(BORDER_WIDTH,BORDER_WIDTH,BORDER_WIDTH,BORDER_WIDTH));
    panel.setBackground(bg);

    JLabel label = new JLabel("Panel "+(num+1));
    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setOpaque(true);
    panel.add(label, BorderLayout.CENTER);

    return panel;
  }

  JPanel createSelectPanel() {
    JPanel panel = new JPanel();

    JButton prevButton = new JButton("≪");
    prevButton.addActionListener(e -> cardLayout.previous(this));
    panel.add(prevButton);

    for(int i=0; i<panelColors.length; i++) {
      JButton button = new JButton(""+(i+1));
      final String name = getName(i);
      button.addActionListener(e -> cardLayout.show(this, name));
      button.setBackground(panelColors[i]);
      panel.add(button);
    }

    JButton nextButton = new JButton("≫");
    nextButton.addActionListener(e -> cardLayout.next(this));
    panel.add(nextButton);

    return panel;
  }
}
