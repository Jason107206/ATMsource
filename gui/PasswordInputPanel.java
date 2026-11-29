package gui;

import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.COLOR_TEXT_ERROR;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_INPUT;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import component.JTextFieldInt;

public class PasswordInputPanel extends JPanel {

    private JPanel panel_title = new JPanel();
    private JLabel label_title = new JLabel();

    private JPanel panel_main = new JPanel();
    private JLabel label_main = new JLabel();

    private JPanel panel_inputEmpty = new JPanel();
    private JLabel label_inputEmpty = new JLabel();

    private JPanel panel_passwordInput = new JPanel();
    private JPasswordField inputField_password = new JPasswordField();

    public PasswordInputPanel() {
        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 5));
        panel_main.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 10) * 5));
        panel_inputEmpty.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 5));
        panel_passwordInput.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 10));

        panel_title.setBackground(COLOR_BACKGROUND);
        panel_main.setBackground(COLOR_BACKGROUND);
        panel_inputEmpty.setBackground(COLOR_BACKGROUND);
        panel_passwordInput.setBackground(COLOR_BACKGROUND);
        inputField_password.setBackground(COLOR_BACKGROUND);

        label_title.setForeground(COLOR_TEXT);
        label_main.setForeground(COLOR_TEXT);
        label_inputEmpty.setForeground(COLOR_TEXT_ERROR);
        inputField_password.setForeground(COLOR_TEXT);

        panel_passwordInput.setBorder(BORDER);
        inputField_password.setBorder(null);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        panel_title.setLayout(new BorderLayout());
        panel_main.setLayout(new BorderLayout());
        panel_inputEmpty.setLayout(new BorderLayout());
        panel_passwordInput.setLayout(new BorderLayout());

        label_title.setText("Please enter your PIN:");
        label_main.setText("For your security, please cover the keypad when you are typing your PIN.");
        label_main.setIcon(new ImageIcon("img/image.png"));
        label_inputEmpty.setText("PIN could not be empty.");

        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_main.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_inputEmpty.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        inputField_password.setFont(new Font(FONT_FAMILY, Font.BOLD, FONT_SIZE_INPUT));

        inputField_password.setDocument(new JTextFieldInt());

        label_main.setHorizontalTextPosition(JLabel.TRAILING);
        ;
        label_title.setHorizontalAlignment(JLabel.CENTER);
        label_main.setHorizontalAlignment(JLabel.CENTER);
        label_inputEmpty.setHorizontalAlignment(JLabel.CENTER);
        inputField_password.setHorizontalAlignment(JPasswordField.CENTER);

        panel_title.add(label_title, BorderLayout.CENTER);
        panel_main.add(label_main, BorderLayout.CENTER);
        panel_inputEmpty.add(label_inputEmpty, BorderLayout.CENTER);
        panel_passwordInput.add(inputField_password, BorderLayout.CENTER);

        this.add(panel_title);
        this.add(panel_main);
        this.add(panel_inputEmpty);
        this.add(panel_passwordInput);

        label_inputEmpty.setVisible(false);
    }

    public JTextField getPasswordInput() {
        return inputField_password;
    }

    public void setErrorMsgVisible(boolean isVisible) {
        label_inputEmpty.setVisible(isVisible);
    }
}
