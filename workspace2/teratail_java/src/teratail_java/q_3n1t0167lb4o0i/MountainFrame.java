package teratail_java.q_3n1t0167lb4o0i;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MountainFrame extends JFrame {
  public static void main(String[] args) {
    new MountainFrame().setVisible(true); //Window を生成・表示
  }

  public MountainFrame() {
    super("The Mountain");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(330, 650);
    setLocationRelativeTo(null);

    DrawingPanel drawingPanel = new DrawingPanel();
    drawingPanel.add(260,400,30,30,Color.RED); //四角を追加
    drawingPanel.add(100,100,30,30,Color.BLUE);
    drawingPanel.add(150,300,20,40,Color.GREEN);

    //contentpaneを取得しそこにパネルを配置
    Container contentPane = getContentPane();
    contentPane.add(drawingPanel);
  }
}

class DrawingPanel extends JPanel {
  //四角塗りつぶし
  private class Square {
    final int x, y, width, height;
    final Color color;
    Square(int x, int y, int width, int height, Color color) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.color = color;
    }
    void draw(Graphics g) {
      g.setColor(color);
      g.fillRect(x, y, width, height);
    }
  };
  private List<Square> squareList = new ArrayList<>();

  void add(int x, int y, int width, int height, Color color) {
    synchronized(squareList) {
      squareList.add(new Square(x, y, width, height, color));
    }
    repaint();
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);

    Square[] squares;
    synchronized(squareList) {
      squares = squareList.toArray(new Square[squareList.size()]);
    }
    for(Square square : squares) square.draw(g);
  }
}
