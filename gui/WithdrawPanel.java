package gui;

import javax.swing.JPanel;
import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.COLOR_TEXT_ERROR;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.FONT_SIZE_OPTION;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Locale;
import java.util.function.IntConsumer;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

public class WithdrawPanel extends JPanel {

    private JPanel panel_title = new JPanel();
    private JLabel label_title = new JLabel();
    private JLabel label_message = new JLabel("Choose an amount or cancel the transaction.");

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

    private IntConsumer onWithdraw;
    private Runnable onCancel;
    private Runnable onExit;
    private boolean withdrawalComplete;

    public WithdrawPanel() {
        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 3));
        panel_menu.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 6) * 3));
        panel_custom.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 6));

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

        panel_option1.setBorder(BORDER);
        panel_option2.setBorder(BORDER);
        panel_option3.setBorder(BORDER);
        panel_option4.setBorder(BORDER);
        panel_option5.setBorder(BORDER);
        panel_option6.setBorder(BORDER);
        panel_custom.setBorder(BORDER);
        textField_custom.setBorder(BORDER);
        button_confirm.setBorder(BORDER);

        label_title.setForeground(COLOR_TEXT);
        label_message.setForeground(COLOR_TEXT);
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

        label_title.setText("Withdrawal Menu - Choose a withdrawal amount");
        label_option1.setText("HKD 100");
        label_option2.setText("HKD 500");
        label_option3.setText("HKD 1000");
        label_option4.setText("HKD 2000");
        label_option5.setText("HKD 5000");
        label_option6.setText("Cancel transaction");
        label_custom.setText("Custom amount (multiple of 100):");
        button_confirm.setText("Confirm");

        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_message.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_option1.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option2.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option3.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option4.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option5.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_option6.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        label_custom.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        textField_custom.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
        button_confirm.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));

        label_title.setHorizontalAlignment(JLabel.CENTER);
        label_message.setHorizontalAlignment(JLabel.CENTER);
        label_message.setBorder(BorderFactory.createEmptyBorder(12, 16, 20, 16));
        label_message.setName("withdrawalMessage");
        label_option1.setHorizontalAlignment(JLabel.CENTER);
        label_option2.setHorizontalAlignment(JLabel.CENTER);
        label_option3.setHorizontalAlignment(JLabel.CENTER);
        label_option4.setHorizontalAlignment(JLabel.CENTER);
        label_option5.setHorizontalAlignment(JLabel.CENTER);
        label_option6.setHorizontalAlignment(JLabel.CENTER);
        textField_custom.setHorizontalAlignment(JTextField.CENTER);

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
        panel_title.add(label_message, BorderLayout.SOUTH);

        textField_custom.setName("withdrawalCustomAmount");
        textField_custom.setToolTipText("Enter a multiple of HKD 100, or 0 to cancel.");
        textField_custom.addActionListener(event -> submitCustomAmount());
        button_confirm.setName("withdrawalConfirm");
        button_confirm.addActionListener(event -> submitCustomAmount());

        makeClickable(panel_option1, label_option1, () -> requestWithdrawal(100));
        makeClickable(panel_option2, label_option2, () -> requestWithdrawal(500));
        makeClickable(panel_option3, label_option3, () -> requestWithdrawal(1000));
        makeClickable(panel_option4, label_option4, () -> requestWithdrawal(2000));
        makeClickable(panel_option5, label_option5, () -> requestWithdrawal(5000));
        makeClickable(panel_option6, label_option6, this::cancel);

        bindKey(KeyEvent.VK_F1, "withdraw100", () -> requestWithdrawal(100));
        bindKey(KeyEvent.VK_F2, "withdraw500", () -> requestWithdrawal(500));
        bindKey(KeyEvent.VK_F3, "withdraw1000", () -> requestWithdrawal(1000));
        bindKey(KeyEvent.VK_F4, "withdraw2000", () -> requestWithdrawal(2000));
        bindKey(KeyEvent.VK_F5, "withdraw5000", () -> requestWithdrawal(5000));
        bindKey(KeyEvent.VK_F6, "cancelWithdrawal", this::cancel);
        bindKey(KeyEvent.VK_ESCAPE, "exitWithdrawal", () -> {
            if (onExit != null) {
                onExit.run();
            } else {
                cancel();
            }
        });
        bindKey(KeyEvent.VK_ENTER, "confirmWithdrawal", this::submitCustomAmount);

        this.add(panel_title, BorderLayout.NORTH);
        this.add(panel_menu, BorderLayout.CENTER);
        this.add(panel_custom, BorderLayout.SOUTH);
    }

    public JTextField getCustomAmountInput() {
        return textField_custom;
    }

    public void setOnWithdraw(IntConsumer onWithdraw) {
        this.onWithdraw = onWithdraw;
    }

    public void setOnCancel(Runnable onCancel) {
        this.onCancel = onCancel;
    }

    public void setOnExit(Runnable onExit) {
        this.onExit = onExit;
    }

    public void showError(String message) {
        label_message.setForeground(COLOR_TEXT_ERROR);
        label_message.setText("<html><div style='text-align:center;'>"
                + message.replace("\n", "<br>") + "</div></html>");
    }

    public void showSuccess(int amount) {
        withdrawalComplete = true;
        label_title.setText("Withdrawal successful");
        label_message.setForeground(COLOR_TEXT);
        label_message.setText(String.format(Locale.US, "Please take your cash: HKD %,.2f", (double) amount));
        label_option1.setEnabled(false);
        label_option2.setEnabled(false);
        label_option3.setEnabled(false);
        label_option4.setEnabled(false);
        label_option5.setEnabled(false);
        label_option6.setText("Return to menu");
        label_custom.setText("Amount withdrawn (HKD):");
        textField_custom.setText(Integer.toString(amount));
        textField_custom.setEnabled(false);
        button_confirm.setText("Return to menu");
        button_confirm.requestFocusInWindow();
    }

    private void requestWithdrawal(int amount) {
        if (!withdrawalComplete && onWithdraw != null) {
            onWithdraw.accept(amount);
        }
    }

    private void submitCustomAmount() {
        if (withdrawalComplete) {
            cancel();
            return;
        }

        final int customAmount;
        try {
            customAmount = Integer.parseInt(textField_custom.getText().trim());
        } catch (NumberFormatException exception) {
            showError("Enter a whole number in HKD (multiple of 100).");
            textField_custom.requestFocusInWindow();
            return;
        }

        if (customAmount == 0) {
            cancel();
        } else {
            requestWithdrawal(customAmount);
        }
    }

    private void cancel() {
        if (onCancel != null) {
            onCancel.run();
        }
    }

    private void makeClickable(JPanel panel, JLabel label, Runnable action) {
        MouseAdapter listener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (javax.swing.SwingUtilities.isLeftMouseButton(event)) {
                    action.run();
                }
            }
        };
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.addMouseListener(listener);
        label.addMouseListener(listener);
    }

    private void bindKey(int keyCode, String name, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyCode, 0), name);
        getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                action.run();
            }
        });
    }
}
