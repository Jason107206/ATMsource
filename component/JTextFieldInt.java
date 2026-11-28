package component;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class JTextFieldInt extends PlainDocument {
    private static final int MAX_LENGTH = 9;

    public JTextFieldInt() {
        super();
    }

    public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
        if (str == null)
            return;

        if (getLength() + str.length() <= MAX_LENGTH)
            super.insertString(offs, str, a);
    }
}
