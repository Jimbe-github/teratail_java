package teratail_java.q_9uc7u8pf4rfyv0;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class SwingTest extends JFrame {
  private static String[] header = { "日付", "氏名", "振り仮名", "内容", "住所", "金額", "備考", };

  public static void main(String args[]) {
    new SwingTest().setVisible(true);
  }

  SwingTest() {
    super("Sample");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1000, 1080);

    DefaultTableModel tableModel = new DefaultTableModel(header, 0);

    JTable table = new JTable(tableModel);
    table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
    table.getTableHeader().setReorderingAllowed(false);
    table.setRowHeight(30);
    table.setFont(new Font("SansSerif", Font.BOLD, 20));
    table.getColumnModel().getColumn(0).setCellRenderer(new DateCellRenderer());

    JButton btn1 = new JButton("追加");
    btn1.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        InputDataPanel inputDataPanel = new InputDataPanel();
        int option = JOptionPane.showOptionDialog(SwingTest.this, inputDataPanel, "追加", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, null);
        if(option != JOptionPane.OK_OPTION) return;

        tableModel.addRow(inputDataPanel.getRowDatas());
      }
    });

    JButton btn2 = new JButton("削除");
    btn2.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        int option = JOptionPane.showConfirmDialog(SwingTest.this, "削除しますか？", "選択", JOptionPane.YES_NO_OPTION);
        if(option != JOptionPane.YES_OPTION) return;

        int[] selection = table.getSelectedRows();
        for(int i = selection.length - 1; i >= 0; i--) {
          tableModel.removeRow(table.convertRowIndexToModel(selection[i]));
        }
      }
    });

    add(new JScrollPane(table), BorderLayout.CENTER);
    add(btn1, BorderLayout.NORTH);
    add(btn2, BorderLayout.SOUTH);
  }

  class DateCellRenderer extends DefaultTableCellRenderer {
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
      super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

      setText(createDateFormat().format((Date)value));
      return this;
    }
  }

  private static DateFormat createDateFormat() {
    return new SimpleDateFormat("yyyy/MM/dd/ (E) HH:mm:ss");
  }

  class InputDataPanel extends JPanel {
    private Date date;
    private JTextField nameText, howToReadText, contentsText, addressText, moneyText, etcText;

    InputDataPanel() {
      super(new GridBagLayout());

      date = new Date();

      GridBagConstraints gbc = new GridBagConstraints();

      JTextField dateText = createViews("日付", gbc);
      dateText.setEditable(false);
      dateText.setText(createDateFormat().format(date));

      nameText = createViews("氏名", gbc);
      howToReadText = createViews("振り仮名", gbc);
      contentsText = createViews("内容", gbc);
      addressText = createViews("住所", gbc);
      moneyText = createViews("金額", gbc);
      etcText = createViews("備考", gbc);
    }

    private JTextField createViews(String labelText, GridBagConstraints gbc) {
      gbc.gridx = 0;
      add(new JLabel(labelText), gbc);
      gbc.gridx = 1;
      JTextField textfield = new JTextField(20);
      add(textfield, gbc);
      return textfield;
    }

    Object[] getRowDatas() {
      return new Object[]{ date, nameText.getText(), howToReadText.getText(), contentsText.getText(), addressText.getText(), moneyText.getText(), etcText.getText()};
    }
  }
}