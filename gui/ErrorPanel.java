package gui;

import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ErrorPanel extends JPanel {

    private JPanel panel_main = new JPanel();
    private JLabel label_errorMsg = new JLabel();
    private JLabel label_goodBye = new JLabel();

    public ErrorPanel() {

        this.setBackground(COLOR_BACKGROUND);
        panel_main.setBackground(COLOR_BACKGROUND);
        label_errorMsg.setForeground(COLOR_TEXT);
        label_goodBye.setForeground(COLOR_TEXT);

        this.setLayout(new BorderLayout());
        panel_main.setLayout(new BoxLayout(panel_main, BoxLayout.Y_AXIS));

        label_goodBye.setText("Please try again.");
        label_errorMsg.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_goodBye.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_errorMsg.setAlignmentX(CENTER_ALIGNMENT);
        label_goodBye.setAlignmentX(CENTER_ALIGNMENT);

        panel_main.add(Box.createVerticalGlue());
        panel_main.add(label_errorMsg);
        panel_main.add(Box.createRigidArea(new Dimension(SCREEN_WIDTH, 24)));
        panel_main.add(label_goodBye);
        panel_main.add(Box.createVerticalGlue());

        this.add(panel_main, BorderLayout.CENTER);
    }

    public void setErrorMsg(String errorMsg) {
        label_errorMsg.setText(errorMsg);
    }

}
