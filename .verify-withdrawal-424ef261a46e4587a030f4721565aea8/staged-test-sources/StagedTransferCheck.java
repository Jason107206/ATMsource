import component.ATMMenu;
import gui.*;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.swing.*;

public class StagedTransferCheck {
    private static int checks;
    private static int scenarios;

    private static final class Fixture {
        final Screen host = new Screen();
        final JPanel main = new JPanel();
        final JPanel exit = new JPanel();
        final BankDatabase database = new BankDatabase();
        final Transfer transfer = new Transfer(12345, host, database, null);
        int canceled;
        int exited;
        Fixture() {
            host.setPanel(main);
            transfer.execute(() -> { canceled++; host.setPanel(main); },
                    () -> { exited++; host.setPanel(exit); });
        }
        TransferEntryPanel entry() { return (TransferEntryPanel) host.getContentPane(); }
        TransferPanel review() { return (TransferPanel) host.getContentPane(); }
        void enter(String text) {
            entry().getInput().setText(text);
            entry().getInput().postActionEvent();
        }
        void review(String amount) { enter("98765"); enter(amount); }
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            try {
                sequentialFlow();
                navigationAndClear();
                editingAndBack();
                invalidRecipients();
                invalidAmounts();
                insufficientFunds();
                confirmationRecheck();
                cancellation();
                exiting();
                zeroCancellation();
                normalizedAndFractional();
                confirmationGuards();
                defaultNavigation();
                sideButtonAndMouseEvents();

                completeATMFlow();
                previews(new File(args[0]));
            } catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        });
        System.out.println("PASS: " + scenarios + " staged-flow scenarios, " + checks + " assertions");
    }

    private static void sequentialFlow() {
        Fixture f = new Fixture();
        check(f.host.getContentPane() instanceof TransferRecipientPanel, "Transfer must start with recipient entry");
        check(count(f.entry(), JTextField.class) == 1, "Recipient must be the only input on its screen");
        check(count(f.entry(), JButton.class) == 0, "Entry must use a side-button menu, not desktop buttons");
        noKeyLabels(f.entry());
        f.enter("98765");
        check(f.host.getContentPane() instanceof TransferAmountPanel, "Recipient must advance to a separate amount panel");
        check(count(f.entry(), JTextField.class) == 1, "Amount must be the only input on its screen");
        unchanged(f, "Recipient entry must not move funds");
        f.enter("100.5");
        check(f.host.getContentPane() instanceof TransferPanel, "Amount must advance to the confirmation menu");
        check(count(f.review(), JTextField.class) == 0 && count(f.review(), JButton.class) == 0,
                "Confirmation must be a menu with read-only details");
        check(label(f.review(), "transferRecipientSummary").getText().contains("98765"), "Review must show recipient");
        check(label(f.review(), "transferAmountSummary").getText().contains("100.50"), "Review must show amount");
        noKeyLabels(f.review());
        unchanged(f, "Review must not move funds");
        TransferPanel result = f.review();
        result.getMenu().selectOption(3);
        balances(f, 899.5, 1099.5, 300.5, 300.5, "Confirm must transfer once");
        check(label(result, "transferAvailableBalance").getText().contains("899.50"), "Result must refresh balance");
        check(f.transfer.confirmTransfer() != null, "A repeated confirmation must be rejected");
        noKeyLabels(result);
        result.getMenu().selectOption(1);
        result.getMenu().selectOption(2);
        balances(f, 899.5, 1099.5, 300.5, 300.5, "Blank result options must not debit");
        result.getMenu().selectOption(3);
        result.getMenu().selectOption(3);
        check(f.host.getContentPane() == f.main && f.canceled == 1, "Return must navigate once");
        scenarios++;
    }

    private static void navigationAndClear() {
        Fixture f = new Fixture();
        f.entry().getInput().setText("abc");
        f.entry().getMenu().selectOption(1);
        check(entryMessage(f).contains("valid recipient"), "Continue must validate entry");
        f.entry().getMenu().selectOption(2);
        check(f.entry().getInput().getText().isEmpty(), "Clear must remove input");
        check(entryMessage(f).trim().isEmpty(), "Clear must remove the validation message");
        f.enter("98765");
        TransferEntryPanel oldAmount = f.entry();
        oldAmount.getMenu().selectOption(3);
        check(f.host.getContentPane() instanceof TransferRecipientPanel, "Back from amount must return to recipient");
        check(f.entry().getInput().getText().equals("98765"), "Back must preserve the selected recipient");
        oldAmount.getInput().setText("100");
        oldAmount.getMenu().selectOption(1);
        check(f.host.getContentPane() instanceof TransferRecipientPanel, "A detached panel cannot change the active step");
        unchanged(f, "Back must not transfer money");
        f.entry().getMenu().selectOption(3);
        check(f.host.getContentPane() == f.main, "Back from the first step must return to the main menu");
        scenarios++;
    }

    private static void editingAndBack() {
        Fixture f = new Fixture();
        f.review("100.5");
        f.review().getMenu().selectOption(1);
        check(f.host.getContentPane() instanceof TransferRecipientPanel, "Change recipient must open recipient entry");
        check(f.transfer.confirmTransfer() != null, "Editing must invalidate confirmation");
        f.enter("98765");
        check(f.entry().getInput().getText().equals("100.5"), "Amount must survive recipient editing");
        f.enter("100.5");
        f.review().getMenu().selectOption(2);
        check(f.host.getContentPane() instanceof TransferAmountPanel, "Change amount must open amount entry");
        f.enter("200");
        f.review().getMenu().selectOption(2);
        f.entry().getMenu().selectOption(3);
        f.entry().getMenu().selectOption(3);
        check(f.host.getContentPane() instanceof TransferPanel, "Back from an editor must restore the reviewed details");
        unchanged(f, "Editing must not transfer money");
        f.review().getMenu().selectOption(3);
        balances(f, 800, 1000, 400, 400, "Confirmation must use the latest edited amount");
        scenarios++;
    }

    private static void invalidRecipients() {
        Fixture f = new Fixture();
        for (String input : new String[] {"", "abc", "-98765", "2147483648", "99999999999999", "12345", "11111"}) {
            f.enter(input);
            check(f.host.getContentPane() instanceof TransferRecipientPanel, "Invalid recipient must stay on recipient entry");
            check(entryMessage(f).contains("account"), "Recipient error must explain the problem");
            unchanged(f, "Invalid recipient cannot move money");
        }
        scenarios++;
    }

    private static void invalidAmounts() {
        Fixture f = new Fixture();
        f.enter("98765");
        String huge = new String(new char[400]).replace('\0', '9');
        for (String input : new String[] {"", "abc", "-100", "100.00", "1.25", "NaN", "Infinity", "1e2", "1.", ".1", huge}) {
            f.enter(input);
            check(f.host.getContentPane() instanceof TransferAmountPanel, "Invalid amount must stay on amount entry");
            check(entryMessage(f).contains("positive amount"), "Invalid amount must explain the supported format");
            unchanged(f, "Invalid amount cannot move money");
        }
        scenarios++;
    }

    private static void insufficientFunds() {
        Fixture f = new Fixture();
        f.enter("98765");
        f.enter("1100");
        check(entryMessage(f).contains("Insufficient funds"), "Pending funds must not be transferable");
        unchanged(f, "Insufficient funds cannot move money");
        f.enter("1000");
        f.review().getMenu().selectOption(3);
        balances(f, 0, 200, 1200, 1200, "A transfer may use all available funds while preserving pending funds");
        scenarios++;
    }

    private static void confirmationRecheck() {
        Fixture f = new Fixture();
        f.review("800");
        f.database.debit(12345, 500);
        f.review().getMenu().selectOption(3);
        check(f.host.getContentPane() instanceof TransferAmountPanel, "Rejected confirmation must return to amount entry");
        check(entryMessage(f).contains("Insufficient funds"), "Changed funds must be explained");
        check(f.entry().getInput().getText().equals("800"), "Rejected amount must be preserved for correction");
        balances(f, 500, 700, 200, 200, "Confirm must recheck current funds before any transfer");
        check(f.transfer.confirmTransfer() != null, "Failed confirmation must invalidate its review");
        f.enter("400");
        f.review().getMenu().selectOption(3);
        balances(f, 100, 300, 600, 600, "A corrected transfer must succeed after a fresh review");
        scenarios++;
    }

    private static void cancellation() {
        for (int stage = 0; stage < 3; stage++) {
            Fixture f = new Fixture();
            if (stage >= 1) f.enter("98765");
            if (stage == 2) f.enter("100");
            JPanel previous = (JPanel) f.host.getContentPane();
            ATMMenu menu = menu(previous);
            menu.selectOption(4);
            menu.selectOption(4);
            menu.selectOption(1);
            unchanged(f, "Canceling any step must preserve balances");
            check(f.host.getContentPane() == f.main && f.canceled == 1, "Cancel must navigate once");
            check(f.transfer.confirmTransfer() != null, "Canceled details must not remain confirmable");
            scenarios++;
        }
    }

    private static void exiting() {
        for (int stage = 0; stage < 3; stage++) {
            Fixture f = new Fixture();
            if (stage >= 1) f.enter("98765");
            if (stage == 2) f.enter("100");
            JPanel panel = (JPanel) f.host.getContentPane();
            key((JComponent) panel, KeyEvent.VK_ESCAPE);
            menu(panel).selectOption(4);
            unchanged(f, "Exiting any step must preserve balances");
            check(f.exited == 1 && f.canceled == 0 && f.host.getContentPane() == f.exit,
                    "Exit must not be overwritten by a detached panel");
            scenarios++;
        }
    }

    private static void zeroCancellation() {
        Fixture recipient = new Fixture();
        recipient.enter("0");
        check(recipient.canceled == 1, "Recipient zero must cancel");
        unchanged(recipient, "Zero cancellation cannot move funds");
        for (String value : new String[] {"0", "0.0"}) {
            Fixture f = new Fixture();
            f.enter("98765");
            f.enter(value);
            check(f.canceled == 1, "Amount zero must cancel");
            unchanged(f, "Amount cancellation cannot move funds");
        }
        scenarios++;
    }

    private static void normalizedAndFractional() {
        Fixture f = new Fixture();
        f.enter(" 00098765 ");
        f.enter(" 000100.0 ");
        f.review().getMenu().selectOption(2);
        check(f.entry().getInput().getText().equals("100"), "Editing must restore a valid input format");
        f.enter("0.1");
        f.review().getMenu().selectOption(3);
        balances(f, 999.9, 1199.9, 200.1, 200.1, "One-decimal transfers must retain their value");
        scenarios++;
    }

    private static void confirmationGuards() {
        Fixture f = new Fixture();
        check(f.transfer.confirmTransfer() != null, "Confirm must require a review");
        check(f.transfer.reviewTransfer("98765", "100") == null, "A valid review must be accepted");
        check(f.transfer.reviewTransfer("12345", "100") != null, "An invalid review must be rejected");
        check(f.transfer.confirmTransfer() != null, "An invalid review must clear any previous review");
        unchanged(f, "Confirmation guards must preserve money");
        scenarios++;
    }

    private static void defaultNavigation() {
        Screen screen = new Screen();
        JPanel previous = new JPanel();
        screen.setPanel(previous);
        new Transfer(12345, screen, new BankDatabase(), null).execute();
        check(screen.getContentPane() instanceof TransferRecipientPanel, "execute() must start recipient entry");
        ((TransferEntryPanel) screen.getContentPane()).getMenu().selectOption(4);
        check(screen.getContentPane() == previous, "Default navigation must remember the previous screen");
        scenarios++;
    }

    private static void sideButtonAndMouseEvents() {
        AtomicInteger signal = new AtomicInteger();
        ATMMenu menu = new ATMMenu();
        for (int slot = 1; slot <= 4; slot++) {
            final int expected = slot;
            menu.setOption(slot, "Option " + slot, () -> signal.set(expected));
            key(menu, KeyEvent.VK_F1 + slot - 1);
            check(signal.get() == slot, "The internal signal must select its corresponding side-button position");
        }
        signal.set(0);
        click(find(menu, JLabel.class, "atmOption2Label"));
        check(signal.get() == 2, "Option text must also respond to mouse selection");
        signal.set(0);
        click(find(menu, JPanel.class, "atmOption3"));
        check(signal.get() == 3, "The whole option panel must respond to mouse selection");
        noKeyLabels(menu);
        scenarios++;
    }

    private static void completeATMFlow() {
        ATM atm = new ATM();
        Screen host = Screen.lastCreated;
        atm.run();
        listenerKey((JComponent) host.getContentPane(), KeyEvent.VK_Q);
        PasswordInputPanel password = (PasswordInputPanel) host.getContentPane();
        password.getPasswordInput().setText("54321");
        listenerKey(password.getPasswordInput(), KeyEvent.VK_Q); if (host.getContentPane() instanceof PasswordInputPanel) listenerKey(password.getPasswordInput(), KeyEvent.VK_ENTER);
        check(host.getContentPane() instanceof MenuPanel, "Authentication must reach the main menu");
        click(find((MenuPanel) host.getContentPane(), JLabel.class, "atmOption3Label"));
        check(host.getContentPane() instanceof TransferRecipientPanel, "Main-menu selection must open recipient entry");
        TransferEntryPanel recipient = (TransferEntryPanel) host.getContentPane();
        recipient.getInput().setText("98765");
        click(find(recipient, JLabel.class, "atmOption1Label"));
        TransferEntryPanel amount = (TransferEntryPanel) host.getContentPane();
        amount.getInput().setText("100.5");
        click(find(amount, JLabel.class, "atmOption1Label"));
        TransferPanel summary = (TransferPanel) host.getContentPane();
        click(find(summary, JLabel.class, "atmOption3Label"));
        click(find(summary, JLabel.class, "atmOption3Label"));
        check(host.getContentPane() instanceof MenuPanel, "Result must return to main menu");
        ((MenuPanel) host.getContentPane()).getMenu().selectOption(1);
        check(host.getContentPane() instanceof BalancePanel, "Balance navigation must remain functional");
        check(labelContaining((Container) host.getContentPane(), "Available Balance: HKD 899.50") != null,
                "Balance must reflect the transfer");
        listenerKey((JComponent) host.getContentPane(), KeyEvent.VK_F3);
        ((MenuPanel) host.getContentPane()).getMenu().selectOption(2);
        check(host.getContentPane() instanceof WithdrawPanel, "Withdrawal must remain accessible");
        WithdrawPanel withdrawal = (WithdrawPanel) host.getContentPane();
        noKeyLabels(withdrawal);
        key(withdrawal, KeyEvent.VK_F1);
        noKeyLabels(withdrawal);
        key(withdrawal, KeyEvent.VK_F6);
        check(host.getContentPane() instanceof MenuPanel, "Withdrawal must still return to the main menu");
        scenarios++;
    }

    private static void previews(File directory) throws Exception {
        Fixture f = new Fixture();
        render((JPanel) f.host.getContentPane(), new File(directory, "recipient.png"));
        f.enter("98765");
        render((JPanel) f.host.getContentPane(), new File(directory, "amount.png"));
        f.enter("100.5");
        render(f.review(), new File(directory, "review.png"));
        f.review().getMenu().selectOption(3);
        render(f.review(), new File(directory, "success.png"));
    }

    private static ATMMenu menu(JPanel panel) {
        return panel instanceof TransferEntryPanel ? ((TransferEntryPanel) panel).getMenu()
                : ((TransferPanel) panel).getMenu();
    }
    private static String entryMessage(Fixture f) {
        return label(f.entry(), "transferEntryMessage").getText();
    }
    private static void noKeyLabels(Container root) {
        for (Component c : root.getComponents()) {
            if (c instanceof JLabel) {
                String text = ((JLabel) c).getText();
                check(text == null || !Pattern.compile("\\bF\\d+\\b").matcher(text).find(),
                        "Function-key names must not be shown on screen");
            }
            if (c instanceof Container) noKeyLabels((Container) c);
        }
    }
    private static int count(Container root, Class<?> type) {
        int count = 0;
        for (Component c : root.getComponents()) {
            if (type.isInstance(c)) count++;
            if (c instanceof Container) count += count((Container) c, type);
        }
        return count;
    }
    private static void key(JComponent component, int code) {
        Object name = component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(KeyStroke.getKeyStroke(code, 0));
        check(name != null, "Required control signal must have a binding");
        component.getActionMap().get(name).actionPerformed(new ActionEvent(component, ActionEvent.ACTION_PERFORMED, name.toString()));
    }
    private static void listenerKey(JComponent component, int code) {
        KeyEvent event = new KeyEvent(component, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, code, KeyEvent.CHAR_UNDEFINED);
        for (KeyListener listener : component.getKeyListeners()) listener.keyPressed(event);
    }
    private static void click(Component component) {
        check(component != null, "The selectable option must exist");
        MouseEvent event = new MouseEvent(component, MouseEvent.MOUSE_CLICKED, System.currentTimeMillis(),
                0, 1, 1, 1, false, MouseEvent.BUTTON1);
        for (MouseListener listener : component.getMouseListeners()) listener.mouseClicked(event);
    }
    private static JLabel label(Container root, String name) { return find(root, JLabel.class, name); }
    private static <T extends Component> T find(Container root, Class<T> type, String name) {
        for (Component c : root.getComponents()) {
            if (type.isInstance(c) && name.equals(c.getName())) return type.cast(c);
            if (c instanceof Container) {
                T found = find((Container) c, type, name);
                if (found != null) return found;
            }
        }
        return null;
    }
    private static JLabel labelContaining(Container root, String text) {
        for (Component c : root.getComponents()) {
            if (c instanceof JLabel && ((JLabel) c).getText() != null && ((JLabel) c).getText().contains(text)) return (JLabel) c;
            if (c instanceof Container) {
                JLabel found = labelContaining((Container) c, text);
                if (found != null) return found;
            }
        }
        return null;
    }
    private static void render(JPanel panel, File target) throws Exception {
        panel.setSize(944, 681);
        layout(panel);
        layout(panel);
        JLabel fourth = find(panel, JLabel.class, "atmOption4Label"); if (fourth != null) { check(!fourth.getText().isEmpty(), "The fourth option must remain visible"); check(fourth.getWidth() > 0 && fourth.getHeight() > 0, "The fourth option must have visible bounds"); System.out.println(panel.getClass().getSimpleName() + ": " + fourth.getText() + " " + fourth.getBounds()); } BufferedImage image = new BufferedImage(944, 681, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        panel.printAll(graphics);
        graphics.dispose();
        ImageIO.write(image, "png", target);
    }
    private static void layout(Container container) {
        container.doLayout();
        for (Component c : container.getComponents()) if (c instanceof Container) layout((Container) c);
    }
    private static void unchanged(Fixture f, String reason) { balances(f, 1000, 1200, 200, 200, reason); }
    private static void balances(Fixture f, double a, double b, double c, double d, String reason) {
        check(Math.abs(f.database.getAvailableBalance(12345) - a) < 0.000001, reason);
        check(Math.abs(f.database.getTotalBalance(12345) - b) < 0.000001, reason);
        check(Math.abs(f.database.getAvailableBalance(98765) - c) < 0.000001, reason);
        check(Math.abs(f.database.getTotalBalance(98765) - d) < 0.000001, reason);
    }
    private static void check(boolean condition, String reason) {
        checks++;
        if (!condition) throw new AssertionError(reason);
    }
}