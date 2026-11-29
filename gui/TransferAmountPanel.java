package gui;

import java.util.Locale;

public class TransferAmountPanel extends TransferEntryPanel {
    private static final long serialVersionUID = 1L;

    public TransferAmountPanel() {
        super("Transfer amount (HKD)",
                "Enter a whole amount or one decimal place, for example 100.5.", "transferAmount");
    }

    public void setTransferDetails(int recipient, double availableBalance) {
        setContext(String.format(Locale.US,
                "Recipient account: %d  |  Available balance: HKD %,.2f", recipient, availableBalance));
    }
}
