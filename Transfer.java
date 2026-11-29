// Transfer.java
// Represents a fund transfer ATM transaction

import java.math.BigDecimal;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import gui.TransferAmountPanel;
import gui.TransferEntryPanel;
import gui.TransferPanel;
import gui.TransferRecipientPanel;

public class Transfer extends Transaction {
    private int recipient;
    private double amount;
    private boolean reviewPending;
    private boolean completed;
    private boolean active;
    private JPanel currentPanel;
    private Runnable onReturnToMenu;
    private Runnable onExit;

    public Transfer(int userAccountNumber, Screen atmScreen,
            BankDatabase atmBankDatabase, Keypad atmKeypad) {
        super(userAccountNumber, atmScreen, atmBankDatabase);
        // Keep the keypad parameter for existing callers; Swing now supplies input.
    }

    @Override
    public void execute() {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::execute);
            return;
        }
        JPanel previousPanel = (JPanel) getScreen().getContentPane();
        Runnable returnToPreviousPanel = () -> getScreen().setPanel(previousPanel);
        execute(returnToPreviousPanel, returnToPreviousPanel);
    }

    public void execute(Runnable onReturnToMenu, Runnable onExit) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> execute(onReturnToMenu, onExit));
            return;
        }
        this.onReturnToMenu = onReturnToMenu;
        this.onExit = onExit;
        active = true;
        completed = false;
        reviewPending = false;
        recipient = 0;
        amount = 0;
        showRecipientPanel();
    }

    private void showRecipientPanel() {
        reviewPending = false;
        TransferRecipientPanel panel = new TransferRecipientPanel();
        if (recipient > 0) panel.getInput().setText(Integer.toString(recipient));
        configureEntry(panel);
        panel.setOnSubmit(input -> {
            if (!isCurrent(panel) || completed) return;
            if (input.matches("0+")) {
                cancel();
                return;
            }

            final int requestedRecipient;
            try {
                requestedRecipient = parseRecipient(input);
            } catch (NumberFormatException exception) {
                panel.showError("Enter a valid recipient account number.");
                return;
            }
            String errorMessage = validateRecipient(requestedRecipient);
            if (errorMessage != null) {
                panel.showError(errorMessage);
                return;
            }
            recipient = requestedRecipient;
            showAmountPanel(null);
        });
        panel.setOnBack(() -> {
            if (!isCurrent(panel)) return;
            if (amount > 0) {
                String errorMessage = reviewTransfer(Integer.toString(recipient), amountText());
                if (errorMessage == null) {
                    showReviewPanel();
                } else {
                    showAmountPanel(errorMessage);
                }
            } else {
                cancel();
            }
        });
        showEntry(panel);
    }

    private void showAmountPanel(String errorMessage) {
        reviewPending = false;
        TransferAmountPanel panel = new TransferAmountPanel();
        panel.setTransferDetails(recipient, getBankDatabase().getAvailableBalance(getAccountNumber()));
        if (amount > 0) panel.getInput().setText(amountText());
        configureEntry(panel);
        panel.setOnSubmit(input -> {
            if (!isCurrent(panel) || completed) return;
            if (input.matches("0+(\\.0)?")) {
                cancel();
                return;
            }
            String validationError = reviewTransfer(Integer.toString(recipient), input);
            if (validationError != null) {
                panel.showError(validationError);
            } else {
                showReviewPanel();
            }
        });
        panel.setOnBack(() -> {
            if (isCurrent(panel)) showRecipientPanel();
        });
        showEntry(panel);
        if (errorMessage != null) panel.showError(errorMessage);
    }

    private void showReviewPanel() {
        TransferPanel panel = new TransferPanel();
        panel.setTransferDetails(recipient, amount, getBankDatabase().getAvailableBalance(getAccountNumber()));
        panel.setOnEditRecipient(() -> {
            if (isCurrent(panel) && !completed) showRecipientPanel();
        });
        panel.setOnEditAmount(() -> {
            if (isCurrent(panel) && !completed) showAmountPanel(null);
        });
        panel.setOnConfirm(() -> {
            if (!isCurrent(panel) || completed) return;
            String errorMessage = confirmTransfer();
            if (errorMessage != null) {
                showAmountPanel(errorMessage);
            } else {
                panel.setTransferDetails(recipient, amount,
                        getBankDatabase().getAvailableBalance(getAccountNumber()));
                panel.showSuccess();
            }
        });
        panel.setOnCancel(() -> {
            if (isCurrent(panel)) cancel();
        });
        panel.setOnExit(() -> {
            if (isCurrent(panel)) exit();
        });
        currentPanel = panel;
        getScreen().setPanel(panel);
    }

    private void configureEntry(TransferEntryPanel panel) {
        panel.setOnCancel(() -> {
            if (isCurrent(panel)) cancel();
        });
        panel.setOnExit(() -> {
            if (isCurrent(panel)) exit();
        });
    }

    private void showEntry(TransferEntryPanel panel) {
        currentPanel = panel;
        getScreen().setPanel(panel, panel.getInput());
    }

    private boolean isCurrent(JPanel panel) {
        return active && currentPanel == panel && getScreen().getContentPane() == panel;
    }

    private void cancel() {
        active = false;
        reviewPending = false;
        onReturnToMenu.run();
    }

    private void exit() {
        active = false;
        reviewPending = false;
        onExit.run();
    }

    private String amountText() {
        return BigDecimal.valueOf(amount).stripTrailingZeros().toPlainString();
    }

    // Validate and store a review without changing either account's balance.
    String reviewTransfer(String recipientInput, String amountInput) {
        reviewPending = false;
        if (completed) return "This transfer has already been completed.";

        final int requestedRecipient;
        try {
            requestedRecipient = parseRecipient(recipientInput);
        } catch (NumberFormatException exception) {
            return "Enter a valid recipient account number.";
        }
        String recipientError = validateRecipient(requestedRecipient);
        if (recipientError != null) return recipientError;

        String amountText = amountInput == null ? "" : amountInput.trim();
        if (!amountText.matches("[0-9]+(\\.[0-9])?")) {
            return "Enter a positive amount with at most one decimal place.";
        }
        double requestedAmount = Double.parseDouble(amountText);
        String errorMessage = validateTransfer(requestedRecipient, requestedAmount);
        if (errorMessage != null) return errorMessage;

        recipient = requestedRecipient;
        amount = requestedAmount;
        reviewPending = true;
        return null;
    }

    // Confirm once, checking the latest balance before any money is moved.
    String confirmTransfer() {
        if (completed) return "This transfer has already been completed.";
        if (!reviewPending) return "Review your transfer details before confirming.";

        reviewPending = false;
        String errorMessage = validateTransfer(recipient, amount);
        if (errorMessage != null) return errorMessage;

        getBankDatabase().transfer(getAccountNumber(), recipient, amount);
        completed = true;
        return null;
    }

    private static int parseRecipient(String input) {
        String text = input == null ? "" : input.trim();
        if (!text.matches("[0-9]+")) throw new NumberFormatException();
        return Integer.parseInt(text);
    }

    private String validateRecipient(int requestedRecipient) {
        if (requestedRecipient <= 0) return "Enter a valid recipient account number.";
        if (requestedRecipient == getAccountNumber()) return "Cannot transfer to the same account.";
        if (!getBankDatabase().accountExists(requestedRecipient)) {
            return "Recipient account not found.\nPlease check the account number.";
        }
        return null;
    }

    private String validateTransfer(int requestedRecipient, double requestedAmount) {
        String recipientError = validateRecipient(requestedRecipient);
        if (recipientError != null) return recipientError;
        if (!Double.isFinite(requestedAmount) || requestedAmount <= 0
                || BigDecimal.valueOf(requestedAmount).stripTrailingZeros().scale() > 1) {
            return "Enter a positive amount with at most one decimal place.";
        }
        if (requestedAmount > getBankDatabase().getAvailableBalance(getAccountNumber())) {
            return "Insufficient funds in your account.\nPlease enter a smaller amount.";
        }
        return null;
    }
}
