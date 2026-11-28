package gui;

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
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DecimalFormat;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BalancePanel extends JPanel {

    private JPanel panel_balance = new JPanel();
    private JLabel label_availableBalance = new JLabel();
    private JLabel label_totalBalance = new JLabel();

    private JPanel panel_menu = new JPanel();
    private JPanel panel_option1 = new JPanel();
    private JPanel panel_option2 = new JPanel();
    private JPanel panel_option3 = new JPanel();
    private JPanel panel_option4 = new JPanel();

    private JLabel label_option1 = new JLabel();
    private JLabel label_option2 = new JLabel();
    private JLabel label_option3 = new JLabel();
    private JLabel label_option4 = new JLabel();

    public BalancePanel() {

        panel_balance.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 3) * 2));
        panel_menu.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 3));

        panel_balance.setBackground(COLOR_BACKGROUND);
        panel_menu.setBackground(COLOR_BACKGROUND);
        panel_option1.setBackground(COLOR_BACKGROUND);
        panel_option2.setBackground(COLOR_BACKGROUND);
        panel_option3.setBackground(COLOR_BACKGROUND);
        panel_option4.setBackground(COLOR_BACKGROUND);

        panel_option1.setBorder(BORDER);
        panel_option2.setBorder(BORDER);
        panel_option3.setBorder(BORDER);
        panel_option4.setBorder(BORDER);

        label_availableBalance.setForeground(COLOR_TEXT);
        label_totalBalance.setForeground(COLOR_TEXT);
        label_option1.setForeground(COLOR_TEXT);
        label_option2.setForeground(COLOR_TEXT);
        label_option3.setForeground(COLOR_TEXT);
        label_option4.setForeground(COLOR_TEXT);

        this.setLayout(new BorderLayout());
        panel_balance.setLayout(new BoxLayout(panel_balance, BoxLayout.Y_AXIS));
        panel_menu.setLayout(new GridLayout(0, 2));
        panel_option1.setLayout(new BorderLayout());
        panel_option2.setLayout(new BorderLayout());
        panel_option3.setLayout(new BorderLayout());
        panel_option4.setLayout(new BorderLayout());

        label_option1.setText("Withdraw cash");
        label_option2.setText("");
        label_option3.setText("Return to Menu");
        label_option4.setText("Exit");

        label_availableBalance.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_totalBalance.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_option1.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option2.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option3.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option4.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));

        label_option1.setHorizontalAlignment(JLabel.CENTER);
        label_option2.setHorizontalAlignment(JLabel.CENTER);
        label_option3.setHorizontalAlignment(JLabel.CENTER);
        label_option4.setHorizontalAlignment(JLabel.CENTER);
        label_availableBalance.setAlignmentX(CENTER_ALIGNMENT);
        label_totalBalance.setAlignmentX(CENTER_ALIGNMENT);

        panel_option1.add(label_option1, BorderLayout.CENTER);
        panel_option2.add(label_option2, BorderLayout.CENTER);
        panel_option3.add(label_option3, BorderLayout.CENTER);
        panel_option4.add(label_option4, BorderLayout.CENTER);

        panel_menu.add(panel_option1);
        panel_menu.add(panel_option2);
        panel_menu.add(panel_option3);
        panel_menu.add(panel_option4);

        panel_balance.add(Box.createVerticalGlue());
        panel_balance.add(label_totalBalance);
        panel_balance.add(Box.createRigidArea(new Dimension(SCREEN_WIDTH, 24)));
        panel_balance.add(label_availableBalance);
        panel_balance.add(Box.createVerticalGlue());

        this.add(panel_balance, BorderLayout.NORTH);
        this.add(panel_menu, BorderLayout.CENTER);
    }

    public void setBalance(double available, double total) {
        label_availableBalance.setText("Available Balance: HKD " + new DecimalFormat("#0.00").format(available));
        label_totalBalance.setText("Total Balance: HKD " + new DecimalFormat("#0.00").format(total));
    }

}
