package gui;

import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GoodbyePanel extends JPanel {

    private JLabel label_GoodBye = new JLabel();

    public GoodbyePanel() {

        this.setBackground(COLOR_BACKGROUND);
        label_GoodBye.setForeground(COLOR_TEXT);

        this.setLayout(new BorderLayout());

        label_GoodBye.setText("Thank you for using our ATM.");
        label_GoodBye.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_GoodBye.setHorizontalAlignment(JLabel.CENTER);

        this.add(label_GoodBye, BorderLayout.CENTER);
    }

}
