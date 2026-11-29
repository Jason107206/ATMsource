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
import javax.swing.JLabel;
import javax.swing.JPanel;
import component.ATMMenu;

public class MenuPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final ATMMenu menu = new ATMMenu();
    private transient Runnable onBalance;
    private transient Runnable onWithdraw;
    private transient Runnable onTransfer;
    private transient Runnable onExit;

    public MenuPanel() {
        super(new BorderLayout());
        JPanel panel_title = new JPanel(new BorderLayout());
        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, (SCREEN_HEIGHT / 3) * 2));
        panel_title.setBackground(COLOR_BACKGROUND);
        JLabel label_title = new JLabel("Main Menu", JLabel.CENTER);
        label_title.setForeground(COLOR_TEXT);
        label_title.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        panel_title.add(label_title, BorderLayout.CENTER);

        menu.setOption(1, "View my balance", () -> run(onBalance));
        menu.setOption(2, "Withdraw cash", () -> run(onWithdraw));
        menu.setOption(3, "Transfer funds", () -> run(onTransfer));
        menu.setOption(4, "Exit", () -> run(onExit));
        add(panel_title, BorderLayout.CENTER);
        add(menu, BorderLayout.SOUTH);
    }

    public ATMMenu getMenu() { return menu; }
    public void setOnBalance(Runnable onBalance) { this.onBalance = onBalance; }
    public void setOnWithdraw(Runnable onWithdraw) { this.onWithdraw = onWithdraw; }
    public void setOnTransfer(Runnable onTransfer) { this.onTransfer = onTransfer; }
    public void setOnExit(Runnable onExit) { this.onExit = onExit; }

    private static void run(Runnable action) {
        if (action != null) action.run();
    }
}
