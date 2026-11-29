package gui;

/** Recipient account entry is a separate step from amount entry. */
public class TransferRecipientPanel extends TransferEntryPanel {
    private static final long serialVersionUID = 1L;

    public TransferRecipientPanel() {
        super("Recipient account number", "Enter the recipient account number using the keypad.", "transferRecipient");
    }
}
