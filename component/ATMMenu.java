package component;

import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_OPTION;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

/** Four option labels corresponding to the ATM's physical side buttons. */
public class ATMMenu extends JPanel {
    private static final long serialVersionUID = 1L;
    private final JLabel[] labels = new JLabel[4];
    private final JPanel[] options = new JPanel[4];
    private final transient Runnable[] actions = new Runnable[4];

    public ATMMenu() {
        super(new GridLayout(0, 2));
        setBackground(COLOR_BACKGROUND);
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 3));
        for (int index = 0; index < options.length; index++) {
            final int option = index + 1;
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(COLOR_BACKGROUND);
            panel.setBorder(BORDER);
            panel.setName("atmOption" + option);
            JLabel label = new JLabel("", JLabel.CENTER);
            label.setForeground(COLOR_TEXT);
            label.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_OPTION));
            label.setName("atmOption" + option + "Label");
            panel.add(label, BorderLayout.CENTER);
            labels[index] = label;
            options[index] = panel;
            MouseAdapter listener = new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent event) {
                    if (SwingUtilities.isLeftMouseButton(event)) selectOption(option);
                }
            };
            panel.addMouseListener(listener);
            label.addMouseListener(listener);
            add(panel);

            // Keyboard signals simulate hardware buttons; key names stay off-screen.
            String actionName = "atmSideButton" + option;
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                    KeyStroke.getKeyStroke(KeyEvent.VK_F1 + index, 0), actionName);
            getActionMap().put(actionName, new AbstractAction() {
                private static final long serialVersionUID = 1L;
                @Override
                public void actionPerformed(ActionEvent event) { selectOption(option); }
            });
        }
    }

    public void setOption(int option, String text, Runnable action) {
        int index = indexOf(option);
        labels[index].setText(text);
        actions[index] = action;
        Cursor cursor = Cursor.getPredefinedCursor(action == null ? Cursor.DEFAULT_CURSOR : Cursor.HAND_CURSOR);
        labels[index].setCursor(cursor);
        options[index].setCursor(cursor);
    }

    /** A physical button controller can call this with positions 1 through 4. */
    public void selectOption(int option) {
        int index = indexOf(option);
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> selectOption(option));
            return;
        }
        Runnable action = actions[index];
        if (action != null) action.run();
    }

    private static int indexOf(int option) {
        if (option < 1 || option > 4) throw new IllegalArgumentException("ATM option must be between 1 and 4.");
        return option - 1;
    }
}
