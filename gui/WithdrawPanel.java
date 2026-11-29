package gui;

import javax.swing.JPanel;
import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.FONT_SIZE_OPTION;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class WithdrawPanel extends JPanel {

  private JPanel panel_title = new JPanel();
  private JLabel label_title = new JLabel();

  private JPanel panel_menu = new JPanel();
  private JPanel panel_option1 = new JPanel();
  private JPanel panel_option2 = new JPanel();
  private JPanel panel_option3 = new JPanel();
  private JPanel panel_option4 = new JPanel();
  private JPanel panel_option5 = new JPanel();
  private JPanel panel_option6 = new JPanel();

  private JLabel label_option1 = new JLabel();
  private JLabel label_option2 = new JLabel();
  private JLabel label_option3 = new JLabel();
  private JLabel label_option4 = new JLabel();
  private JLabel label_option5 = new JLabel();
  private JLabel label_option6 = new JLabel();

  private JPanel panel_custom = new JPanel();
  private JLabel label_custom = new JLabel();
  private JTextField textField_custom = new JTextField(10);
  private JButton button_confirm = new JButton();

  public WithdrawalPanel() {
        // 1. size
        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 3));
        panel_menu.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 6) * 3));
        panel_custom.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 6));

        // 2. Background colour
        this.setBackground(COLOR_BACKGROUND);
        panel_title.setBackground(COLOR_BACKGROUND);
        panel_menu.setBackground(COLOR_BACKGROUND);
        panel_option1.setBackground(COLOR_BACKGROUND);
        panel_option2.setBackground(COLOR_BACKGROUND);
        panel_option3.setBackground(COLOR_BACKGROUND);
        panel_option4.setBackground(COLOR_BACKGROUND);
        panel_option5.setBackground(COLOR_BACKGROUND);
        panel_option6.setBackground(COLOR_BACKGROUND);
        panel_custom.setBackground(COLOR_BACKGROUND);
        textField_custom.setBackground(COLOR_BACKGROUND);
        button_confirm.setBackground(COLOR_BACKGROUND);

        // 3. border setting 
        panel_option1.setBorder(BORDER);
        panel_option2.setBorder(BORDER);
        panel_option3.setBorder(BORDER);
        panel_option4.setBorder(BORDER);
        panel_option5.setBorder(BORDER);
        panel_option6.setBorder(BORDER);
        panel_custom.setBorder(BORDER);
        textField_custom.setBorder(BORDER);
        button_confirm.setBorder(BORDER);

        // 4. colour text
        label_title.setForeground(COLOR_TEXT);
        label_option1.setForeground(COLOR_TEXT);
        label_option2.setForeground(COLOR_TEXT);
        label_option3.setForeground(COLOR_TEXT);
        label_option4.setForeground(COLOR_TEXT);
        label_option5.setForeground(COLOR_TEXT);
        label_option6.setForeground(COLOR_TEXT);
        label_custom.setForeground(COLOR_TEXT);
        textField_custom.setForeground(COLOR_TEXT);
        textField_custom.setCaretColor(COLOR_TEXT);
        button_confirm.setForeground(COLOR_TEXT);

        // 5. Layout setting
        this.setLayout(new BorderLayout());
        panel_title.setLayout(new BorderLayout());
        panel_menu.setLayout(new GridLayout(0, 2));
        panel_option1.setLayout(new BorderLayout());
        panel_option2.setLayout(new BorderLayout());
        panel_option3.setLayout(new BorderLayout());
        panel_option4.setLayout(new BorderLayout());
        panel_option5.setLayout(new BorderLayout());
        panel_option6.setLayout(new BorderLayout());
        panel_custom.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        // 6. text setting 
        label_title.setText("Withdrawal Menu - Choose a withdrawal amount");
        label_option1.setText("HKD 100");
        label_option2.setText("HKD 500");
        label_option3.setText("HKD 1000");
        label_option4.setText("HKD 2000");
        label_option5.setText("HKD 5000");
        label_option6.setText("Cancel transaction");
        label_custom.setText("Custom amount (multiple of 100):");
        button_confirm.setText("Confirm");

        // 7. font setting 
        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_option1.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option2.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option3.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option4.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option5.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option6.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_custom.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        textField_custom.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        button_confirm.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));

        // 8.
        label_title.setHorizontalAlignment(JLabel.CENTER);
        label_option1.setHorizontalAlignment(JLabel.CENTER);
        label_option2.setHorizontalAlignment(JLabel.CENTER);
        label_option3.setHorizontalAlignment(JLabel.CENTER);
        label_option4.setHorizontalAlignment(JLabel.CENTER);
        label_option5.setHorizontalAlignment(JLabel.CENTER);
        label_option6.setHorizontalAlignment(JLabel.CENTER);
        textField_custom.setHorizontalAlignment(JTextField.CENTER);

        // 9. Component
        panel_option1.add(label_option1, BorderLayout.CENTER);
        panel_option2.add(label_option2, BorderLayout.CENTER);
        panel_option3.add(label_option3, BorderLayout.CENTER);
        panel_option4.add(label_option4, BorderLayout.CENTER);
        panel_option5.add(label_option5, BorderLayout.CENTER);
        panel_option6.add(label_option6, BorderLayout.CENTER);

        panel_menu.add(panel_option1);
        panel_menu.add(panel_option2);
        panel_menu.add(panel_option3);
        panel_menu.add(panel_option4);
        panel_menu.add(panel_option5);
        panel_menu.add(panel_option6);

        panel_custom.add(label_custom);
        panel_custom.add(textField_custom);
        panel_custom.add(button_confirm);

        panel_title.add(label_title, BorderLayout.CENTER);

        this.add(panel_title, BorderLayout.NORTH);
        this.add(panel_menu, BorderLayout.CENTER);
        this.add(panel_custom, BorderLayout.SOUTH);
    }
}
