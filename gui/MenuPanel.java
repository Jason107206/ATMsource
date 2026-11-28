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

import javax.swing.JLabel;
import javax.swing.JPanel;

public class MenuPanel extends JPanel {

    private JPanel panel_title = new JPanel();
    private JLabel label_title = new JLabel();

    private JPanel panel_menu = new JPanel();
    private JPanel panel_option1 = new JPanel();
    private JPanel panel_option2 = new JPanel();
    private JPanel panel_option3 = new JPanel();
    private JPanel panel_option4 = new JPanel();

    private JLabel label_option1 = new JLabel();
    private JLabel label_option2 = new JLabel();
    private JLabel label_option3 = new JLabel();
    private JLabel label_option4 = new JLabel();

    public MenuPanel() {

        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 3) * 2));
        panel_menu.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 3));

        panel_title.setBackground(COLOR_BACKGROUND);
        panel_menu.setBackground(COLOR_BACKGROUND);
        panel_option1.setBackground(COLOR_BACKGROUND);
        panel_option2.setBackground(COLOR_BACKGROUND);
        panel_option3.setBackground(COLOR_BACKGROUND);
        panel_option4.setBackground(COLOR_BACKGROUND);

        panel_option1.setBorder(BORDER);
        panel_option2.setBorder(BORDER);
        panel_option3.setBorder(BORDER);
        panel_option4.setBorder(BORDER);

        label_title.setForeground(COLOR_TEXT);
        label_option1.setForeground(COLOR_TEXT);
        label_option2.setForeground(COLOR_TEXT);
        label_option3.setForeground(COLOR_TEXT);
        label_option4.setForeground(COLOR_TEXT);

        this.setLayout(new BorderLayout());
        panel_title.setLayout(new BorderLayout());
        panel_menu.setLayout(new GridLayout(0, 2));
        panel_option1.setLayout(new BorderLayout());
        panel_option2.setLayout(new BorderLayout());
        panel_option3.setLayout(new BorderLayout());
        panel_option4.setLayout(new BorderLayout());

        label_title.setText("Main Menu");
        label_option1.setText("View my balance");
        label_option2.setText("Withdraw cash");
        label_option3.setText("Transfer funds");
        label_option4.setText("Exit");

        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_option1.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option2.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option3.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option4.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));

        label_title.setHorizontalAlignment(JLabel.CENTER);
        label_option1.setHorizontalAlignment(JLabel.CENTER);
        label_option2.setHorizontalAlignment(JLabel.CENTER);
        label_option3.setHorizontalAlignment(JLabel.CENTER);
        label_option4.setHorizontalAlignment(JLabel.CENTER);

        panel_option1.add(label_option1, BorderLayout.CENTER);
        panel_option2.add(label_option2, BorderLayout.CENTER);
        panel_option3.add(label_option3, BorderLayout.CENTER);
        panel_option4.add(label_option4, BorderLayout.CENTER);

        panel_menu.add(panel_option1);
        panel_menu.add(panel_option2);
        panel_menu.add(panel_option3);
        panel_menu.add(panel_option4);

        panel_title.add(label_title, BorderLayout.CENTER);

        this.add(panel_title, BorderLayout.NORTH);
        this.add(panel_menu, BorderLayout.CENTER);
    }
}
