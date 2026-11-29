import java.awt.Container;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// Headless host; production panels and transactions are tested without a native window.
public class Screen {
    public static Screen lastCreated;
    private JPanel panel = new JPanel();
    public Screen() { lastCreated = this; }
    public Container getContentPane() { return panel; }
    public void setPanel(JPanel panel) {
        if (!SwingUtilities.isEventDispatchThread()) throw new AssertionError("Navigation must use the Swing thread");
        this.panel = panel;
    }
    public void setPanel(JPanel panel, JComponent target) { setPanel(panel); }
}