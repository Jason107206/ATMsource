// Screen.java
// Represents the screen of the ATM

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Screen extends JFrame {
   private KeyListener keyListener; // reference to the KeyListener

   public Screen() {
      this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
      this.setResizable(false);
      this.setSize(960, 720);
      this.setTitle("ATM");
      this.setVisible(true);
   }

   public JFrame getScreen() {
      return this;
   }

   public void setPanel(JPanel panel) {
      this.setContentPane(panel);
      this.revalidate();
      this.repaint();
      panel.setFocusable(true);
      panel.requestFocusInWindow();
   }

   public void setPanel(
         JPanel panel,
         JComponent focusTarget) {
      setPanel(panel);
      SwingUtilities.invokeLater(() -> {
         focusTarget.requestFocusInWindow();
      });
   }

   /***
    * Adds a key listener to the screen.
    * 
    * @param key     The key to listen for.
    * @param keyMode The mode of the key event.
    * @param action  The action to perform when the key is pressed.
    */
   public void addKeyListener(
         String key,
         String keyMode,
         Runnable action) {

      if (keyListener != null) {
         return; // KeyListener already added, do not add again
      }

      keyListener = new KeyListener() {
         @Override
         public void keyTyped(java.awt.event.KeyEvent e) {
            if (keyMode == "keyTyped" && e.getKeyChar() == key.charAt(0)) {
               action.run();
            }
         }

         @Override
         public void keyPressed(java.awt.event.KeyEvent e) {
            if (keyMode == "keyPressed" && e.getKeyCode() == KeyEvent.getExtendedKeyCodeForChar(key.charAt(0))) {
               action.run();
            }
         }

         @Override
         public void keyReleased(java.awt.event.KeyEvent e) {
            if (keyMode == "keyReleased" && e.getKeyCode() == KeyEvent.getExtendedKeyCodeForChar(key.charAt(0))) {
               action.run();
            }
         }
      };

      this.addKeyListener(keyListener);
   }

   public void removeKeyListener() {
      this.removeKeyListener(keyListener);
   }

   // displays a message without a carriage return
   public void displayMessage(String message) {
      System.out.print(message);
   } // end method displayMessage

   // display a message with a carriage return
   public void displayMessageLine(String message) {
      System.out.println(message);
   } // end method displayMessageLine

   // display a dollar amount
   public void displayDollarAmount(double amount) {
      System.out.printf("HKD %,.2f", amount);
   } // end method displayDollarAmount
} // end class Screen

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