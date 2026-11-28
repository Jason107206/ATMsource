// ATM.java
// Represents an automated teller machine

import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Timer;

import gui.AccountInputPanel;
import gui.BalancePanel;
import gui.ErrorPanel;
import gui.GoodbyePanel;
import gui.MenuPanel;
import gui.PasswordInputPanel;
import gui.WelcomePanel;
import gui.WithdrawPanel;

public class ATM {
   private boolean cardInserted;
   private boolean userAuthenticated; // whether user is authenticated
   private int currentAccountNumber; // current user's account number
   private Screen screen; // ATM's screen
   private Keypad keypad; // ATM's keypad
   private CashDispenser cashDispenser; // ATM's cash dispenser
   private BankDatabase bankDatabase; // account information database

   private WelcomePanel welcomePanel;
   private GoodbyePanel goodbyePanel;
   private ErrorPanel errorPanel;
   // private AccountInputPanel accountInputPanel;
   private PasswordInputPanel passwordInputPanel;
   private MenuPanel menuPanel;
   private BalancePanel balancePanel;
   private WithdrawPanel withdrawPanel;

   private KeyListener welcomeKeyListener;
   // private KeyListener accountInputKeyListener;
   private KeyListener passwordInputKeyListener;
   private KeyListener menuKeyListener;
   private KeyListener balancKeyListener;

   // constants corresponding to main menu options
   private static final int BALANCE_INQUIRY = 1;
   private static final int WITHDRAWAL = 2;
   private static final int TRANSFER = 3;
   private static final int EXIT = 4;

   private boolean isHKD100Available;
   private boolean isHKD500Available;
   private boolean isHKD1000Available;

   // no-argument ATM constructor initializes instance variables
   public ATM() {
      userAuthenticated = false; // user is not authenticated to start
      currentAccountNumber = 0; // no current account number to start
      screen = new Screen(); // create screen
      // keypad = new Keypad(); // create keypad
      cashDispenser = new CashDispenser(); // create cash dispenser
      bankDatabase = new BankDatabase(); // create acct info database

      checkInventory();
      welcomePanel = new WelcomePanel(isHKD100Available, isHKD500Available, isHKD1000Available);
      welcomeKeyListener = new KeyListener() {

         @Override
         public void keyTyped(KeyEvent e) {
            // No action needed on key typed
         }

         @Override
         public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) { // Check for Enter key
               authenticateUser(); // authenticate user
            }
         }

         @Override
         public void keyReleased(KeyEvent e) {
            // No action needed on key release
         }
      };
      welcomePanel.addKeyListener(welcomeKeyListener);

      errorPanel = new ErrorPanel();
      goodbyePanel = new GoodbyePanel();
   } // end no-argument ATM constructor

   // start ATM
   public void run() {
      // welcome and authenticate user; perform transactions
      checkInventory();
      screen.setPanel(welcomePanel);

      // performTransactions(); // user is now authenticated
   } // end method run

   private void checkInventory() {
      isHKD100Available = cashDispenser.isBanknoteAvailable("HKD100");
      isHKD500Available = cashDispenser.isBanknoteAvailable("HKD500");
      isHKD1000Available = cashDispenser.isBanknoteAvailable("HKD1000");
   }

   private void terminate(String errorMsg) {
      userAuthenticated = false;
      currentAccountNumber = 0;

      if (errorMsg == null)
         screen.setPanel(goodbyePanel);
      else {
         errorPanel.setErrorMsg(errorMsg);
         screen.setPanel(errorPanel);
      }

      Timer timer = new Timer(3000, new AbstractAction() {
         @Override
         public void actionPerformed(ActionEvent evt) {
            screen.setPanel(welcomePanel);
         }
      });

      timer.setRepeats(false);
      timer.start();
   }

   // attempts to authenticate user against database
   private void authenticateUser() {

      passwordInputPanel = new PasswordInputPanel();
      passwordInputKeyListener = new KeyListener() {
         @Override
         public void keyTyped(KeyEvent e) {
            // No action needed on key typed
         }

         @Override
         public void keyPressed(KeyEvent e) {

            if ((e.getKeyCode() >= KeyEvent.VK_0 && e.getKeyCode() <= KeyEvent.VK_9)
                  || (e.getKeyCode() >= KeyEvent.VK_NUMPAD0 && e.getKeyCode() <= KeyEvent.VK_NUMPAD9))
               passwordInputPanel.setErrorMsgVisible(false);

            if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
               terminate(null);

            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
               if (passwordInputPanel.getPasswordInput().getText().isEmpty()) {
                  passwordInputPanel.setErrorMsgVisible(true);
                  return;
               }

               String accountNumber = "12345";
               String pin = passwordInputPanel.getPasswordInput().getText();

               userAuthenticated = bankDatabase.authenticateUser(Integer.parseInt(accountNumber),
                     Integer.parseInt(pin));

               if (userAuthenticated) {
                  currentAccountNumber = Integer.parseInt(accountNumber);
                  performTransactions();
               } else
                  terminate("Invalid account number or PIN.");
            }
         }

         @Override
         public void keyReleased(KeyEvent e) {
            // No action needed on key release
         }
      };
      passwordInputPanel.getPasswordInput().addKeyListener(passwordInputKeyListener);

      screen.setPanel(passwordInputPanel, passwordInputPanel.getPasswordInput());
   } // end method authenticateUser

   // display the main menu and perform transactions
   private void performTransactions() {
      // local variable to store transaction currently being processed

      balancePanel = new BalancePanel();
      balancKeyListener = new KeyListener() {
         @Override
         public void keyTyped(KeyEvent e) {
            // No action needed on key typed
         }

         @Override
         public void keyPressed(KeyEvent e) {

            switch (e.getKeyCode()) {
               case KeyEvent.VK_ESCAPE:
                  terminate(null);
                  break;

               case KeyEvent.VK_F3:
                  screen.setPanel(menuPanel);
                  break;

               case KeyEvent.VK_F4:
                  terminate(null);
                  break;

               default:
                  break;
            }
         }

         @Override
         public void keyReleased(KeyEvent e) {
            // No action needed on key release
         }
      };
      balancePanel.addKeyListener(balancKeyListener);

      menuPanel = new MenuPanel();
      menuKeyListener = new KeyListener() {
         @Override
         public void keyTyped(KeyEvent e) {
            // No action needed on key typed
         }

         @Override
         public void keyPressed(KeyEvent e) {

            switch (e.getKeyCode()) {
               case KeyEvent.VK_F1:
                  BalanceInquiry currentInquiry = (BalanceInquiry) createTransaction(1);
                  currentInquiry.execute(); // execute transaction

                  balancePanel.setBalance(currentInquiry.getAvailableBalance(), currentInquiry.getTotalBalance());
                  screen.setPanel(balancePanel);
                  break;

               case KeyEvent.VK_F4:
                  terminate(null);
                  break;

               default:
                  break;
            }
         }

         @Override
         public void keyReleased(KeyEvent e) {
            // No action needed on key release
         }
      };
      menuPanel.addKeyListener(menuKeyListener);
      screen.setPanel(menuPanel);
   } // end method performTransactions

   // return object of specified Transaction subclass
   private Transaction createTransaction(int type) {
      Transaction temp = null; // temporary Transaction variable

      // determine which type of Transaction to create
      switch (type) {
         case BALANCE_INQUIRY: // create new BalanceInquiry transaction
            temp = new BalanceInquiry(
                  currentAccountNumber, screen, bankDatabase);
            break;
         case WITHDRAWAL: // create new Withdrawal transaction
            temp = new Withdrawal(currentAccountNumber, screen,
                  bankDatabase, keypad, cashDispenser);
            break;
         case TRANSFER: // create new Transfer transaction
            temp = new Transfer(currentAccountNumber, screen,
                  bankDatabase, keypad);
            break;
         case EXIT:
            screen.displayMessageLine("\nExiting the system...");
            System.exit(0);
            break;
      } // end switch

      return temp; // return the newly created object
   } // end method createTransaction
} // end class ATM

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