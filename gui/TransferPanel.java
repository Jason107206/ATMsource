package gui;

import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.Locale;
import javax.swing.AbstractAction;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import component.ATMMenu;

/** Transfer review and result menu, following MenuPanel's four-option layout. */
public class TransferPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final JLabel label_title = createLabel("Confirm transfer");
    private final JLabel label_recipient = createLabel(" ");
    private final JLabel label_amount = createLabel(" ");
    private final JLabel label_balance = createLabel(" ");
    private final JLabel label_message = createLabel("Please check the recipient and amount before confirming.");
    private final ATMMenu menu = new ATMMenu();
    private transient Runnable onEditRecipient;
    private transient Runnable onEditAmount;
    private transient Runnable onConfirm;
    private transient Runnable onCancel;
    private transient Runnable onExit;

    public TransferPanel() {
        super(new BorderLayout());
        setBackground(COLOR_BACKGROUND);
        JPanel panel_details = new JPanel();
        panel_details.setLayout(new BoxLayout(panel_details, BoxLayout.Y_AXIS));
        panel_details.setBackground(COLOR_BACKGROUND);
        panel_details.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 3) * 2));
        panel_details.add(Box.createVerticalGlue());
        panel_details.add(label_title);
        panel_details.add(Box.createVerticalStrut(32));
        panel_details.add(label_recipient);
        panel_details.add(Box.createVerticalStrut(16));
        panel_details.add(label_amount);
        panel_details.add(Box.createVerticalStrut(16));
        panel_details.add(label_balance);
        panel_details.add(Box.createVerticalStrut(32));
        panel_details.add(label_message);
        panel_details.add(Box.createVerticalGlue());

        label_recipient.setName("transferRecipientSummary");
        label_amount.setName("transferAmountSummary");
        label_balance.setName("transferAvailableBalance");
        label_message.setName("transferMessage");
        menu.setOption(1, "Change recipient", () -> run(onEditRecipient));
        menu.setOption(2, "Change amount", () -> run(onEditAmount));
        menu.setOption(3, "Confirm transfer", () -> run(onConfirm));
        menu.setOption(4, "Cancel transaction", () -> run(onCancel));

        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exitTransferReview");
        getActionMap().put("exitTransferReview", new AbstractAction() {
            private static final long serialVersionUID = 1L;
            @Override
            public void actionPerformed(ActionEvent event) { run(onExit); }
        });
        add(panel_details, BorderLayout.CENTER);
        add(menu, BorderLayout.SOUTH);
    }

    public ATMMenu getMenu() { return menu; }

    public void setTransferDetails(int recipient, double amount, double availableBalance) {
        label_recipient.setText("Recipient account: " + recipient);
        label_amount.setText(String.format(Locale.US, "Transfer amount: HKD %,.2f", amount));
        label_balance.setText(String.format(Locale.US, "Available balance: HKD %,.2f", availableBalance));
    }

    public void setOnEditRecipient(Runnable onEditRecipient) { this.onEditRecipient = onEditRecipient; }
    public void setOnEditAmount(Runnable onEditAmount) { this.onEditAmount = onEditAmount; }
    public void setOnConfirm(Runnable onConfirm) { this.onConfirm = onConfirm; }
    public void setOnCancel(Runnable onCancel) { this.onCancel = onCancel; }
    public void setOnExit(Runnable onExit) { this.onExit = onExit; }

    public void showSuccess() {
        label_title.setText("Transfer successful");
        label_message.setText("Your transfer has been completed.");
        menu.setOption(1, "", null);
        menu.setOption(2, "", null);
        menu.setOption(3, "Return to menu", () -> run(onCancel));
        menu.setOption(4, "Exit", () -> run(onExit));
    }

    private static void run(Runnable action) {
        if (action != null) action.run();
    }

    private static JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(COLOR_TEXT);
        label.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label.setAlignmentX(CENTER_ALIGNMENT);
        return label;
    }
}
