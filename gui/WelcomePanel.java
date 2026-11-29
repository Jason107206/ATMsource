package gui;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import component.Banknotes;

import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_BACKGROUND_DARK;
import static constant.Constant.COLOR_BACKGROUND_LIGHT;
import static constant.Constant.COLOR_HKD100;
import static constant.Constant.COLOR_HKD1000;
import static constant.Constant.COLOR_HKD500;
import static constant.Constant.COLOR_PRIMARY_DARK;
import static constant.Constant.COLOR_PRIMARY_LIGHT;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_HEADING;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class WelcomePanel extends JPanel {

    private JPanel panel_availableCash = new JPanel();
    private JLabel label_availableCash = new JLabel();

    private JPanel panel_options = new JPanel();
    private JLabel label_insertCard = new JLabel();
    private JLabel label_pressEnter = new JLabel();
    private JLabel label_or = new JLabel();

    private JPanel panel_title = new JPanel();
    private JLabel label_title = new JLabel();

    public WelcomePanel(
            boolean isHKD100Available,
            boolean isHKD500Available,
            boolean isHKD1000Available) {

        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 10));
        panel_options.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 10) * 8));
        panel_availableCash.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 10));

        panel_title.setBackground(COLOR_BACKGROUND);
        panel_options.setBackground(COLOR_BACKGROUND);
        panel_availableCash.setBackground(COLOR_BACKGROUND);

        panel_title.setBorder(null);
        panel_availableCash.setBorder(BORDER);

        label_title.setForeground(COLOR_TEXT);
        label_insertCard.setForeground(COLOR_TEXT);
        label_availableCash.setForeground(COLOR_TEXT);

        panel_options.setLayout(new BorderLayout());
        this.setLayout(new BorderLayout());

        label_title.setText("XXX Bank ATM");
        label_insertCard.setText("Welcome! Please Insert Card.");
        label_availableCash.setText("Available Note: ");

        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_insertCard.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_availableCash.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));

        label_insertCard.setHorizontalAlignment(JLabel.CENTER);

        panel_title.add(label_title);
        panel_options.add(label_insertCard, BorderLayout.CENTER);
        panel_availableCash.add(label_availableCash);

        if (isHKD100Available) {
            panel_availableCash.add(new Banknotes("HKD", "100", COLOR_HKD100));
        }

        if (isHKD500Available) {
            panel_availableCash.add(new Banknotes("HKD", "500", COLOR_HKD500));
        }

        if (isHKD1000Available) {
            panel_availableCash.add(new Banknotes("HKD", "1000", COLOR_HKD1000));
        }

        this.add(panel_title, BorderLayout.NORTH);
        this.add(panel_options, BorderLayout.CENTER);
        this.add(panel_availableCash, BorderLayout.SOUTH);
    }

}
