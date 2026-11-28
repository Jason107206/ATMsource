package constant;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public class Constant {
    public static final int SCREEN_WIDTH = 960;
    public static final int SCREEN_HEIGHT = 720;

    public static final String FONT_FAMILY = "Arial";

    public static final int FONT_SIZE_HEADING = 20;
    public static final int FONT_SIZE_NORMAL = 20;
    public static final int FONT_SIZE_INPUT = 20;
    public static final int FONT_SIZE_OPTION = 20;

    public static final Color COLOR_HKD1000 = new Color(0xE6BD5A);
    public static final Color COLOR_HKD500 = new Color(0xC49A75);
    public static final Color COLOR_HKD100 = new Color(0xE39A9A);

    public static final Color COLOR_BACKGROUND = Color.BLACK;
    public static final Color COLOR_BACKGROUND_CONTRAST = null;
    public static final Color COLOR_TEXT = new Color(0xEEFF41);
    public static final Color COLOR_TEXT_CONTRAST = Color.BLACK;
    public static final Color COLOR_TEXT_ERROR = Color.RED;

    public static final Color COLOR_BACKGROUND_DARK = new Color(0x373737);
    public static final Color COLOR_BACKGROUND_LIGHT = new Color(0xE6E6E6);

    public static final Color COLOR_PRIMARY_LIGHT = new Color(0x000000);
    public static final Color COLOR_PRIMARY_DARK = new Color(0xEEFF41);

    public static final Border BORDER = BorderFactory.createLineBorder(Color.BLUE, 1);
}
