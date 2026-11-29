// Withdrawal.java
// Represents a withdrawal ATM transaction

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import gui.WithdrawPanel;

public class Withdrawal extends Transaction {
   private int amount; // amount to withdraw
   private final CashDispenser cashDispenser;
   private boolean completed;
   private boolean active;

   // Withdrawal constructor
   public Withdrawal(int userAccountNumber, Screen atmScreen,
         BankDatabase atmBankDatabase, Keypad atmKeypad,
         CashDispenser atmCashDispenser) {
      // initialize superclass variables
      super(userAccountNumber, atmScreen, atmBankDatabase);

      // Keep the keypad parameter for existing callers; Swing now supplies input.
      cashDispenser = atmCashDispenser;
   } // end Withdrawal constructor

   // Open the withdrawal panel and return to the current panel when canceled.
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

   // Navigation belongs to ATM; transaction validation and dispensing stay here.
   public void execute(Runnable onReturnToMenu, Runnable onExit) {
      if (!SwingUtilities.isEventDispatchThread()) {
         SwingUtilities.invokeLater(() -> execute(onReturnToMenu, onExit));
         return;
      }

      completed = false;
      active = true;
      amount = 0;

      Screen screen = getScreen();
      WithdrawPanel panel = new WithdrawPanel();
      panel.setOnWithdraw(requestedAmount -> {
         if (!active || completed || screen.getContentPane() != panel) {
            return;
         }

         String errorMessage = withdrawAmount(requestedAmount);
         if (errorMessage != null) {
            panel.showError(errorMessage);
         } else {
            panel.showSuccess(amount);
         }
      });
      panel.setOnCancel(() -> {
         if (active && screen.getContentPane() == panel) {
            active = false;
            onReturnToMenu.run();
         }
      });
      panel.setOnExit(() -> {
         if (active && screen.getContentPane() == panel) {
            active = false;
            onExit.run();
         }
      });

      screen.setPanel(panel, panel.getCustomAmountInput());
   }

   // Returns an error message on failure, or null after a successful withdrawal.
   String withdrawAmount(int requestedAmount) {
      if (completed) {
         return "This withdrawal has already been completed.";
      }
      if (requestedAmount <= 0 || requestedAmount % 100 != 0) {
         return "Enter a positive withdrawal amount in multiples of HKD 100.";
      }

      BankDatabase bankDatabase = getBankDatabase();
      if (requestedAmount > bankDatabase.getAvailableBalance(getAccountNumber())) {
         return "Insufficient funds in your account.\nPlease choose a smaller amount.";
      }
      if (!cashDispenser.isSufficientCashAvailable(requestedAmount)) {
         return "Insufficient cash available in the ATM.\nPlease choose a smaller amount.";
      }

      bankDatabase.debit(getAccountNumber(), requestedAmount);
      cashDispenser.dispenseCash(requestedAmount);
      amount = requestedAmount;
      completed = true;
      return null;
   }
} // end class Withdrawal

/**************************************************************************
 * (C) Copyright 1992-2007 by Deitel & Associates, Inc. and *
 * Pearson Education, Inc. All Rights Reserved. *
 * *
 * DISCLAIMER: The authors and publisher of this book have used their *
 * best efforts in preparing the book. These efforts include the *
 * development, research, and testing of the theories and programs *
 * to determine their effectiveness. The authors and publisher make *
 * no warranty of any kind, expressed or implied, with regard to these *
 * programs or to the documentation contained in these books. The authors *
 * and publisher shall not be liable in any event for incidental or *
 * consequential damages in connection with, or arising out of, the *
 * furnishing, performance, or use of these programs. *
 *************************************************************************/
