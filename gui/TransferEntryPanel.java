package gui;

import static constant.Constant.BORDER;
import static constant.Constant.COLOR_BACKGROUND;
import static constant.Constant.COLOR_TEXT;
import static constant.Constant.COLOR_TEXT_ERROR;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_INPUT;
import static constant.Constant.FONT_SIZE_NORMAL;
import static constant.Constant.SCREEN_HEIGHT;
import static constant.Constant.SCREEN_WIDTH;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import component.ATMMenu;
import component.JTextFieldInt;

/** Shared layout for the separate recipient and amount entry screens. */
public abstract class TransferEntryPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final JTextField input = new JTextField();
    private final JLabel label_context = new JLabel(" ", JLabel.CENTER);
    private final JLabel label_error = new JLabel(" ", JLabel.CENTER);
    private final ATMMenu menu = new ATMMenu();
    private transient Consumer<String> onSubmit;
    private transient Runnable onBack;
    private transient Runnable onCancel;
    private transient Runnable onExit;

    protected TransferEntryPanel(String title, String instruction, String fieldName) {
        super(new BorderLayout());
        setBackground(COLOR_BACKGROUND);
        JPanel panel_title = new JPanel(new BorderLayout());
        panel_title.setBackground(COLOR_BACKGROUND);
        panel_title.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT / 5));
        JLabel label_title = createLabel(title);
        label_title.setLabelFor(input);
        panel_title.add(label_title, BorderLayout.CENTER);

        JPanel panel_input = new JPanel(new GridBagLayout());
        panel_input.setBackground(COLOR_BACKGROUND);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(8, 24, 8, 24);
        label_context.setForeground(COLOR_TEXT);
        label_context.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        panel_input.add(label_context, constraints);
        constraints.gridy++;
        panel_input.add(createLabel(instruction), constraints);

        input.setName(fieldName);
        input.setBackground(COLOR_BACKGROUND);
        input.setForeground(COLOR_TEXT);
        input.setCaretColor(COLOR_TEXT);
        input.setHorizontalAlignment(JTextField.CENTER);
        input.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_INPUT));
        input.setPreferredSize(new Dimension(700, 52));
        input.setBorder(BorderFactory.createCompoundBorder(BORDER,
                BorderFactory.createEmptyBorder(8, 16, 8, 16)));
        input.getAccessibleContext().setAccessibleName(title);
        input.getAccessibleContext().setAccessibleDescription(instruction);
        input.addActionListener(event -> submit());
        constraints.gridy++;
        panel_input.add(input, constraints);
        label_error.setName("transferEntryMessage");
        label_error.setForeground(COLOR_TEXT_ERROR);
        label_error.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        label_error.setPreferredSize(new Dimension(700, 68));
        constraints.gridy++;
        panel_input.add(label_error, constraints);

        input.setDocument(new JTextFieldInt());

        menu.setOption(1, "Continue", this::submit);
        menu.setOption(2, "Clear entry", () -> {
            input.setText("");
            label_error.setText(" ");
            input.requestFocusInWindow();
        });
        menu.setOption(3, "Back", () -> {
            if (onBack != null)
                onBack.run();
        });
        menu.setOption(4, "Cancel transaction", () -> {
            if (onCancel != null)
                onCancel.run();
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exitTransferEntry");
        getActionMap().put("exitTransferEntry", new AbstractAction() {
            private static final long serialVersionUID = 1L;

            @Override
            public void actionPerformed(ActionEvent event) {
                if (onExit != null)
                    onExit.run();
            }
        });
        add(panel_title, BorderLayout.NORTH);
        add(panel_input, BorderLayout.CENTER);
        add(menu, BorderLayout.SOUTH);
    }

    public JTextField getInput() {
        return input;
    }

    public ATMMenu getMenu() {
        return menu;
    }

    public void setContext(String text) {
        label_context.setText(text);
    }

    public void setOnSubmit(Consumer<String> onSubmit) {
        this.onSubmit = onSubmit;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    public void setOnCancel(Runnable onCancel) {
        this.onCancel = onCancel;
    }

    public void setOnExit(Runnable onExit) {
        this.onExit = onExit;
    }

    public void showError(String message) {
        label_error.setText("<html><div style='text-align:center;'>"
                + message.replace("\n", "<br>") + "</div></html>");
        input.requestFocusInWindow();
    }

    private void submit() {
        if (onSubmit != null)
            onSubmit.accept(input.getText().trim());
    }

    private static JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(COLOR_TEXT);
        label.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        return label;
    }
}
