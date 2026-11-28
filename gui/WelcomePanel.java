package gui;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import component.Banknotes;

import static constant.Constant.COLOR_BACKGROUND_DARK;
import static constant.Constant.COLOR_BACKGROUND_LIGHT;
import static constant.Constant.COLOR_HKD100;
import static constant.Constant.COLOR_HKD1000;
import static constant.Constant.COLOR_HKD500;
import static constant.Constant.COLOR_PRIMARY_DARK;
import static constant.Constant.COLOR_PRIMARY_LIGHT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_HEADING;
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

        panel_title.setBackground(COLOR_BACKGROUND_LIGHT);
        panel_title.setPreferredSize(new Dimension(960, 84));
        panel_title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        label_title.setText("Welcome!");
        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_HEADING));
        label_title.setForeground(COLOR_PRIMARY_LIGHT);
        panel_title.add(label_title);

        panel_options.setBackground(COLOR_BACKGROUND_DARK);
        panel_options.setPreferredSize(new Dimension(960, 500));
        panel_options.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel_options.setLayout(new GridLayout(1, 3));

        label_insertCard.setText("Insert Card");
        label_insertCard.setFont(new Font(FONT_FAMILY, Font.PLAIN, 28));
        label_insertCard.setForeground(COLOR_PRIMARY_DARK);
        label_insertCard.setPreferredSize(new Dimension(450, 500));
        label_insertCard.setHorizontalAlignment(JLabel.CENTER);
        label_insertCard.setVerticalAlignment(JLabel.CENTER);
        panel_options.add(label_insertCard);

        label_or.setText("OR");
        label_or.setFont(new Font(FONT_FAMILY, Font.PLAIN, 28));
        label_or.setForeground(COLOR_PRIMARY_DARK);
        label_or.setPreferredSize(new Dimension(450, 500));
        label_or.setHorizontalAlignment(JLabel.CENTER);
        label_or.setVerticalAlignment(JLabel.CENTER);
        panel_options.add(label_or);

        label_pressEnter.setText("Press Enter");
        label_pressEnter.setFont(new Font(FONT_FAMILY, Font.PLAIN, 28));
        label_pressEnter.setForeground(COLOR_PRIMARY_DARK);
        label_pressEnter.setPreferredSize(new Dimension(450, 500));
        label_pressEnter.setHorizontalAlignment(JLabel.CENTER);
        label_pressEnter.setVerticalAlignment(JLabel.CENTER);
        panel_options.add(label_pressEnter);

        panel_availableCash.setBackground(COLOR_BACKGROUND_LIGHT);
        panel_availableCash.setPreferredSize(new Dimension(960, 96));
        panel_availableCash.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        label_availableCash.setText("Available Note: ");
        label_availableCash.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_HEADING));
        label_availableCash.setForeground(new Color(0x000000));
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
