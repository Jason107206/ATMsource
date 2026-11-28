package component;

import static constant.Constant.COLOR_BACKGROUND_LIGHT;
import static constant.Constant.FONT_FAMILY;
import static constant.Constant.FONT_SIZE_NORMAL;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Banknotes extends JPanel {
    private JPanel panel_currency = new JPanel();
    private JPanel panel_denomination = new JPanel();

    private JLabel label_currency = new JLabel();
    private JLabel label_denomination = new JLabel();

    public Banknotes(
            String currency,
            String denomination,
            Color color) {
        this.setBackground(COLOR_BACKGROUND_LIGHT);
        this.setPreferredSize(new Dimension(108, 44));
        this.setBorder(BorderFactory.createLineBorder(color, 4));
        this.setLayout(new BorderLayout());

        label_currency.setText(currency);
        label_currency.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        panel_currency.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 2));
        panel_currency.add(label_currency);
        this.add(panel_currency, BorderLayout.WEST);

        label_denomination.setText(denomination);
        label_denomination.setFont(new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL));
        panel_denomination.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 0));
        panel_denomination.add(label_denomination);
        this.add(panel_denomination, BorderLayout.EAST);
    }
}